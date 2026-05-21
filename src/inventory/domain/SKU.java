package inventory.domain;

public record SKU(String value) {

    public SKU {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("SKU invalide");
        }
    }
}