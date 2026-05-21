package sales.domain;

import inventory.domain.Product;
import shared.Money;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {

        if (!product.hasEnoughStock(quantity)) {
            throw new IllegalStateException("Stock insuffisant");
        }

        CartItem existing = items.stream()
                .filter(i -> i.getProduct().equals(product))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            existing.increaseQuantity(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    public void removeProduct(Product product) {

        items.removeIf(
                item -> item.getProduct().equals(product)
        );
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public Money subtotal() {

        Money total = new Money(
                BigDecimal.ZERO,
                "XOF"
        );

        for (CartItem item : items) {
            total = total.add(item.subtotal());
        }

        return total;
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }
}