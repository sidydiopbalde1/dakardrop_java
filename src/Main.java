import inventory.domain.Product;
import inventory.domain.SKU;
import sales.domain.*;
import shared.Money;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        System.out.println(
                "Bienvenue dans notre boutique en ligne !"
        );
        Product tshirt = new Product(
                new SKU("TSHIRT-001"),
                "T-Shirt Nike",
                "Noir XL",
                new Money(
                        new BigDecimal("15000"),
                        "XOF"
                )
        );

        tshirt.addStock(10);

        Cart cart = new Cart();

        cart.addProduct(tshirt, 2);

        Promotion promo =
                new PercentageDiscount(10);

        Order order = new Order(
                cart,
                new Money(
                        new BigDecimal("1500"),
                        "XOF"
                ),
                promo
        );

        System.out.println(
                "Commande créée avec succès"
        );
    }
}
