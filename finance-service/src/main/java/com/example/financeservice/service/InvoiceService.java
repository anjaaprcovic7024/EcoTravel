package com.example.financeservice.service;

import com.example.financeservice.client.BookingClient;
import com.example.financeservice.dto.request.InvoiceRequestDTO;
import com.example.financeservice.dto.response.BookingDTO;
import com.example.financeservice.dto.response.InvoiceResponseDTO;
import com.example.financeservice.factory.CorporateInvoiceFactory;
import com.example.financeservice.factory.InvoiceFactory;
import com.example.financeservice.factory.RegularInvoiceFactory;
import com.example.financeservice.model.Invoice;
import com.example.financeservice.model.InvoiceStatus;
import com.example.financeservice.model.TaxRate;
import com.example.financeservice.repository.InvoiceRepository;
import com.example.financeservice.repository.TaxRateRepository;
import com.example.financeservice.strategy.TaxCalculationContext;
import com.example.financeservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@RefreshScope
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final TaxRateRepository taxRateRepository;
    private final TaxCalculationContext taxCalculationContext;
    private final DtoConverter dtoConverter;
    private final BookingClient bookingClient;
    private final RegularInvoiceFactory regularInvoiceFactory;
    private final CorporateInvoiceFactory corporateInvoiceFactory;

    public List<InvoiceResponseDTO> getAll() {
        return invoiceRepository.findAll().stream()
                .map(dtoConverter::toInvoiceResponseDTO)
                .toList();
    }

    public InvoiceResponseDTO getById(Long id) {
        return invoiceRepository.findById(id)
                .map(dtoConverter::toInvoiceResponseDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Faktura nije pronadjena"));
    }

    public List<InvoiceResponseDTO> filter(InvoiceStatus status, Long bookingId, LocalDate fromDate, LocalDate toDate) {
        return invoiceRepository.findByFilters(status, bookingId, fromDate, toDate).stream()
                .map(dtoConverter::toInvoiceResponseDTO)
                .toList();
    }

    @Transactional
    public InvoiceResponseDTO create(InvoiceRequestDTO dto) {
        validateInvoiceCreation(dto);

        BookingDTO booking = bookingClient.getBookingById(dto.getBookingId());

        String strategyName = getStrategyName(booking);
        taxCalculationContext.setStrategy(strategyName);

        TaxRate taxRate = taxRateRepository.findByTaxName(strategyName)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Poreska stopa nije pronadjena: " + strategyName));

        InvoiceFactory factory = getFactory(booking);
        Invoice invoice = factory.createInvoice(booking, taxRate, dto.getSubtotal(), taxCalculationContext);
        invoice.setDueDate(dto.getDueDate());

        return dtoConverter.toInvoiceResponseDTO(invoiceRepository.save(invoice));
    }

    @Transactional
    public InvoiceResponseDTO updateStatus(Long id, InvoiceStatus newStatus) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Faktura nije pronadjena"));

        invoice.setStatus(newStatus);
        return dtoConverter.toInvoiceResponseDTO(invoiceRepository.save(invoice));
    }

    @Transactional
    public InvoiceResponseDTO cancelInvoice(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Faktura nije pronadjena"));

        if (invoice.getStatus() == InvoiceStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faktura je vec otkazana");
        }

        invoice.setStatus(InvoiceStatus.CANCELLED);
        return dtoConverter.toInvoiceResponseDTO(invoiceRepository.save(invoice));
    }

    private String getStrategyName(BookingDTO booking) {
        return switch (booking.getUnitType()) {
            case "ECO_FRIENDLY" -> "ECO_FRIENDLY_VAT_8";
            case "TOURISM" -> "TOURISM_TAX_15";
            default -> "STANDARD_VAT_20";
        };
    }

    private InvoiceFactory getFactory(BookingDTO booking) {
        if ("CORPORATE".equals(booking.getGuest().getGuestType())) {
            return corporateInvoiceFactory;
        }
        return regularInvoiceFactory;
    }

    private void validateInvoiceCreation(InvoiceRequestDTO dto) {
        boolean hasActiveInvoice = invoiceRepository.findByBookingId(dto.getBookingId()).stream()
                .anyMatch(inv -> inv.getStatus() == InvoiceStatus.PENDING || inv.getStatus() == InvoiceStatus.PAID);

        if (hasActiveInvoice) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vec postoji aktivna faktura za ovu rezervaciju");
        }

        if (dto.getSubtotal() == null || dto.getSubtotal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Subtotal mora biti pozitivan");
        }

        if (dto.getDueDate() != null && dto.getDueDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datum dospeca ne moze biti u proslosti");
        }
    }
}
