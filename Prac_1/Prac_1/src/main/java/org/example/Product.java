package org.example;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data // генерує гетери, сетери, toString, equals, hashCode
@AllArgsConstructor // генерує конструктор зі всіма полями
public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;
}
