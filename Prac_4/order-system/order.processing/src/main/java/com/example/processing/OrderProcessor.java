package com.example.processing;

import com.example.domain.Product;

public class OrderProcessor<T extends Product> {

    public void processOrder(T product) {
        try {
            if (product.getPrice() <= 0) {
                throw new OrderException("Некоректна ціна для товару: " + product.getName());
            }

            String threadName = Thread.currentThread().getName();
            System.out.printf("[%s] Обробка замовлення: %s, Ціна: %.2f%n",
                    threadName, product.getName(), product.getPrice());

            Thread.sleep(500);

        } catch (OrderException e) {
            System.err.println("Помилка: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Потік було перервано");
        }
    }
}