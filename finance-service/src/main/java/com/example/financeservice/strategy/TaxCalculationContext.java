package com.example.financeservice.strategy;

import com.example.financeservice.model.TaxRate;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TaxCalculationContext {

    private final Map<String, TaxCalculationStrategy> strategies = new HashMap<>();
    private TaxCalculationStrategy currentStrategy;

    public TaxCalculationContext(List<TaxCalculationStrategy> strategyList) {
        for (TaxCalculationStrategy strategy : strategyList) {
            strategies.put(strategy.getStrategyName(), strategy);
        }
        if (!strategies.isEmpty()) {
            this.currentStrategy = strategies.get("STANDARD_VAT_20");
        }
    }

    public void setStrategy(String strategyName) {
        TaxCalculationStrategy strategy = strategies.get(strategyName);
        if (strategy != null) {
            this.currentStrategy = strategy;
        }
    }

    public BigDecimal calculateTax(BigDecimal subtotal, TaxRate taxRate) {
        return currentStrategy.calculateTax(subtotal, taxRate);
    }
}
