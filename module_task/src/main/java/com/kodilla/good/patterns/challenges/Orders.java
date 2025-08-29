package com.kodilla.good.patterns.challenges;

import java.util.HashMap;

public class Orders {
    private User user;
    HashMap<Integer, Product> products;

    public Orders(User user) {
        this.user = user;
        products = new HashMap<>();
    }

    public void addProduct(int index, String name, double price) {
        products.put(index, new Product(name, price));
    }

    public User getUser() {
        return user;
    }

    public double calculatePrice() {
        return products.entrySet().stream()
                .mapToDouble(e -> e.getValue().getPrice()).sum();
    }

    public HashMap<Integer, Product> getProducts() {
        return products;
    }
}
