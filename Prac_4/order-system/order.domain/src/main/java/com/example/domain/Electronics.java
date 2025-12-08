package com.example.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString(callSuper = true)
public class Electronics extends Product {
    private String brand;
    private boolean hasWarranty;

    @Builder
    public Electronics(String id, String name, double price, String brand, boolean hasWarranty) {
        super(id, name, price);
        this.brand = brand;
        this.hasWarranty = hasWarranty;
    }
}