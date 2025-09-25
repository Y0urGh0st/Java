package org.example;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;


@Data
public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        if (products.isEmpty()) return "Кошик порожній";
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        products.forEach(p -> sb.append(p).append("\n"));
        sb.append("Загальна вартість: ").append(getTotalPrice()).append(" грн");
        return sb.toString();
    }
}
