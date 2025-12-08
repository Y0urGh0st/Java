package com.example.app;

import com.example.domain.Clothing;
import com.example.domain.Electronics;
import com.example.processing.OrderProcessor;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderManager {


    private static final Faker faker = new Faker(new Locale("uk"));

    public static void main(String[] args) {
        System.out.println("=== Запуск Системи Управління Замовленнями ===");

        List<Electronics> electronicsOrders = generateElectronics(5);
        List<Clothing> clothingOrders = generateClothing(5);

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>();
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>();

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable electronicsTask = () -> {
            System.out.println("-> Запуск партії електроніки...");
            electronicsOrders.forEach(electronicsProcessor::processOrder);
        };

        Runnable clothingTask = () -> {
            System.out.println("-> Запуск партії одягу...");
            clothingOrders.forEach(item -> {
                System.out.println("Підготовка до обробки одягу...");
                clothingProcessor.processOrder(item);
            });
        };

        executor.submit(electronicsTask);
        executor.submit(clothingTask);

        executor.shutdown();
    }

    private static List<Electronics> generateElectronics(int count) {
        List<Electronics> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(Electronics.builder()
                    .id(faker.idNumber().valid())
                    .name("Електроніка: " + faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .brand(faker.company().name())
                    .hasWarranty(faker.bool().bool())
                    .build());
        }
        return list;
    }

    private static List<Clothing> generateClothing(int count) {
        List<Clothing> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(Clothing.builder()
                    .id(faker.idNumber().valid())
                    .name("Одяг: " + faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .material(faker.commerce().material())
                    .build());
        }
        return list;
    }
}