package sales.domain;

import shared.Money;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Order {

    private final UUID id;

    private final List<CartItem> items;

    private final Money subtotal;
    private final Money deliveryFee;
    private final Money total;

    private OrderStatus status;

    public Order(
            Cart cart,
            Money deliveryFee,
            Promotion promotion
    ) {

        if (cart.isEmpty()) {
            throw new IllegalStateException("Commande vide");
        }

        this.id = UUID.randomUUID();

        this.items = List.copyOf(cart.getItems());

        this.subtotal = cart.subtotal();

        this.deliveryFee = deliveryFee;

        Money calculated = subtotal.add(deliveryFee);

        if (promotion != null) {
            calculated = promotion.apply(calculated);
        }

        if (calculated.amount()
                .compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalStateException(
                    "Total invalide"
            );
        }

        this.total = calculated;

        this.status = OrderStatus.EN_PREPARATION;

        for (CartItem item : items) {
            item.getProduct()
                    .removeStock(item.getQuantity());
        }
    }

    public void markAsEnRoute() {

        if (status != OrderStatus.EN_PREPARATION) {
            throw new IllegalStateException(
                    "Transition invalide"
            );
        }

        status = OrderStatus.EN_ROUTE;
    }

    public void markAsDeliveredAndPaid() {

        if (status != OrderStatus.EN_ROUTE) {
            throw new IllegalStateException(
                    "Transition invalide"
            );
        }

        status = OrderStatus.LIVREE_ET_PAYEE;
    }

    public void cancel() {

        if (status == OrderStatus.LIVREE_ET_PAYEE) {
            throw new IllegalStateException(
                    "Impossible d'annuler"
            );
        }

        status = OrderStatus.ANNULEE;

        for (CartItem item : items) {
            item.getProduct()
                    .addStock(item.getQuantity());
        }
    }
}