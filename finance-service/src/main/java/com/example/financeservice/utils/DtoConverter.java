package com.example.financeservice.utils;

import com.example.financeservice.dto.request.PaymentMethodDTO;
import com.example.financeservice.dto.response.InvoiceResponseDTO;
import com.example.financeservice.dto.response.TaxRateDTO;
import com.example.financeservice.dto.response.TransactionResponseDTO;
import com.example.financeservice.model.*;
import org.springframework.stereotype.Component;

@Component
public class DtoConverter {

    public TaxRateDTO toTaxRateDTO(TaxRate taxRate) {
        TaxRateDTO dto = new TaxRateDTO();
        dto.setId(taxRate.getId());
        dto.setTaxName(taxRate.getTaxName());
        dto.setPercentage(taxRate.getPercentage());
        return dto;
    }

    public PaymentMethodDTO toPaymentMethodDTO(PaymentMethod method) {
        PaymentMethodDTO dto = new PaymentMethodDTO();
        dto.setId(method.getId());
        dto.setMethodName(method.getMethodName());
        dto.setIsActive(method.getIsActive());
        return dto;
    }

    public TransactionResponseDTO toTransactionResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(transaction.getId());
        dto.setInvoiceId(transaction.getInvoice().getId());
        dto.setAmount(transaction.getAmount());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setPaymentMethod(toPaymentMethodDTO(transaction.getPaymentMethod()));
        return dto;
    }

    public InvoiceResponseDTO toInvoiceResponseDTO(Invoice invoice) {
        InvoiceResponseDTO dto = new InvoiceResponseDTO();
        dto.setId(invoice.getId());
        dto.setBookingId(invoice.getBookingId());
        dto.setSubtotal(invoice.getSubtotal());
        dto.setTotalAmount(invoice.getTotalAmount());
        dto.setStatus(invoice.getStatus());
        dto.setDueDate(invoice.getDueDate());
        dto.setCreatedAt(invoice.getCreatedAt());
        dto.setCompanyName(invoice.getCompanyName());
        dto.setTaxId(invoice.getTaxId());

        dto.setTaxRate(toTaxRateDTO(invoice.getTaxRate()));

        if (invoice.getTransactions() != null) {
            dto.setTransactions(invoice.getTransactions().stream()
                    .map(this::toTransactionResponseDTO)
                    .toList());
        }

        return dto;
    }
}
