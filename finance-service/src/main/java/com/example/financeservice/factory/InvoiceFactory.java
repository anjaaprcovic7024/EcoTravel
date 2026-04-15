package com.example.financeservice.factory;

import com.example.financeservice.dto.response.BookingDTO;
import com.example.financeservice.model.Invoice;
import com.example.financeservice.model.TaxRate;
import com.example.financeservice.strategy.TaxCalculationContext;

import java.math.BigDecimal;

public interface InvoiceFactory {
    Invoice createInvoice(BookingDTO booking, TaxRate taxRate, BigDecimal subtotal, TaxCalculationContext taxContext);
}
