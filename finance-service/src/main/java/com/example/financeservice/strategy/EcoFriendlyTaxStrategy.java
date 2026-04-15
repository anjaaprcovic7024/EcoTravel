package com.example.financeservice.strategy;

import com.example.financeservice.model.TaxRate;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class EcoFriendlyTaxStrategy implements TaxCalculationStrategy {

    @Override
    public BigDecimal calculateTax(BigDecimal subtotal, TaxRate taxRate) {
        return subtotal.multiply(taxRate.getPercentage()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String getStrategyName() {
        return "ECO_FRIENDLY_VAT_8";
    }
}
