package com.example.financeservice.strategy;

import com.example.financeservice.model.TaxRate;
import java.math.BigDecimal;

public interface TaxCalculationStrategy {
    BigDecimal calculateTax(BigDecimal subtotal, TaxRate taxRate);
    String getStrategyName();
}
