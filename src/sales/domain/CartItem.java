package sales.domain;

import inventory.domain.Product;
import shared.Money;

public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Money subtotal() {
        return product.getUnitPrice().multiply(quantity);
    }

    public void increaseQuantity(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        quantity += amount;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}