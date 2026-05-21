package shared;

import java.math.BigDecimal;

public record Money(BigDecimal amount, String currency) {

    public Money {
        if (amount == null || currency == null) {
            throw new IllegalArgumentException("Valeurs invalides");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Montant négatif interdit");
        }
    }

    public Money add(Money other) {
        verifyCurrency(other);

        return new Money(
                this.amount.add(other.amount),
                currency
        );
    }

    public Money subtract(Money other) {
        verifyCurrency(other);

        BigDecimal result = this.amount.subtract(other.amount);

        if (result.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Résultat négatif");
        }

        return new Money(result, currency);
    }

    public Money multiply(int quantity) {
        return new Money(
                amount.multiply(BigDecimal.valueOf(quantity)),
                currency
        );
    }

    private void verifyCurrency(Money other) {
        if (!currency.equals(other.currency())) {
            throw new IllegalArgumentException("Devise incompatible");
        }
    }
}