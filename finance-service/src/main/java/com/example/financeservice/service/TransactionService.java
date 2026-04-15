package com.example.financeservice.service;

import com.example.financeservice.dto.request.TransactionRequestDTO;
import com.example.financeservice.dto.response.TransactionResponseDTO;
import com.example.financeservice.model.*;
import com.example.financeservice.repository.*;
import com.example.financeservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentMethodRepository paymentMethodRepository;
    private final DtoConverter dtoConverter;

    public List<TransactionResponseDTO> getAll() {
        return transactionRepository.findAll().stream()
                .map(dtoConverter::toTransactionResponseDTO)
                .toList();
    }

    public TransactionResponseDTO getById(Long id) {
        return transactionRepository.findById(id)
                .map(dtoConverter::toTransactionResponseDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transakcija nije pronadjena"));
    }

    @Transactional
    public TransactionResponseDTO create(TransactionRequestDTO dto) {
        Invoice invoice = invoiceRepository.findById(dto.getInvoiceId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Faktura nije pronadjena"));

        if (invoice.getStatus() == InvoiceStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faktura je otkazana");
        }

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faktura je vec placena");
        }

        PaymentMethod paymentMethod = paymentMethodRepository.findById(dto.getPaymentMethodId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nacin placanja nije pronadjen"));

        if (!paymentMethod.getIsActive()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nacin placanja nije aktivan");
        }

        Transaction transaction = new Transaction();
        transaction.setInvoice(invoice);
        transaction.setPaymentMethod(paymentMethod);
        transaction.setAmount(dto.getAmount());

        Transaction saved = transactionRepository.save(transaction);

        BigDecimal paidAmount = invoice.getTransactions().stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .add(dto.getAmount());

        if (paidAmount.compareTo(invoice.getTotalAmount()) >= 0) {
            invoice.setStatus(InvoiceStatus.PAID);
            invoiceRepository.save(invoice);
        }

        return dtoConverter.toTransactionResponseDTO(saved);
    }
}
