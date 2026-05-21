package sales.domain;

import shared.Money;

public interface Promotion {

    Money apply(Money subtotal);
}