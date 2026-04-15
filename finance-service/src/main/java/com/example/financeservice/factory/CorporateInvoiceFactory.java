package com.example.financeservice.factory;

import com.example.financeservice.dto.response.BookingDTO;
import com.example.financeservice.model.Invoice;
import com.example.financeservice.model.InvoiceStatus;
import com.example.financeservice.model.TaxRate;
import com.example.financeservice.strategy.TaxCalculationContext;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class CorporateInvoiceFactory implements InvoiceFactory {

    @Override
    public Invoice createInvoice(BookingDTO booking, TaxRate taxRate, BigDecimal subtotal, TaxCalculationContext taxContext) {
        BigDecimal taxAmount = taxContext.calculateTax(subtotal, taxRate);

        Invoice invoice = new Invoice();
        invoice.setBookingId(booking.getId());
        invoice.setTaxRate(taxRate);
        invoice.setSubtotal(subtotal);
        invoice.setTotalAmount(subtotal.add(taxAmount));
        invoice.setStatus(InvoiceStatus.PENDING);
        invoice.setCompanyName(booking.getGuest().getCompanyName());
        invoice.setTaxId(booking.getGuest().getTaxId());

        return invoice;
    }
}
