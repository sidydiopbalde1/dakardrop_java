package inventory.domain;

import shared.Money;

import java.util.UUID;

public class Product {

    private final UUID id;
    private final SKU sku;

    private final String name;
    private final String description;

    private final Money unitPrice;

    private int stock;

    public Product(
            SKU sku,
            String name,
            String description,
            Money unitPrice
    ) {

        this.id = UUID.randomUUID();
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;

        this.stock = 0;
    }
    public void addStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        stock += quantity;
    }

    public void removeStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        if (stock - quantity < 0) {
            throw new IllegalStateException("Stock insuffisant");
        }

        stock -= quantity;
    }

    public boolean isLowStock(int threshold) {
        return stock < threshold;
    }

    public boolean hasEnoughStock(int quantity) {
        return stock >= quantity;
    }


    public Money getUnitPrice() {
        return unitPrice;
    }

    public int getStock() {
        return stock;
    }

    public String getName() {
        return name;
    }
}