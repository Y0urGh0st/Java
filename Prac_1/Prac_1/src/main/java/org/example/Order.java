package org.example;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Order {
    private List<Product> products;
    private double totalPrice;

    public Order(Cart cart) {
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення:\n");
        products.forEach(p -> sb.append(p).append("\n"));
        sb.append("Загальна вартість: ").append(totalPrice).append(" грн");
        return sb.toString();
    }
}
