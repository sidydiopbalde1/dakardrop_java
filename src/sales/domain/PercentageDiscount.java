package sales.domain;

import shared.Money;

import java.math.BigDecimal;

public class PercentageDiscount implements Promotion {

    private final int percentage;

    public PercentageDiscount(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public Money apply(Money subtotal) {

        BigDecimal reduction = subtotal.amount()
                .multiply(BigDecimal.valueOf(percentage))
                .divide(BigDecimal.valueOf(100));

        return subtotal.subtract(
                new Money(reduction, subtotal.currency())
        );
    }
}