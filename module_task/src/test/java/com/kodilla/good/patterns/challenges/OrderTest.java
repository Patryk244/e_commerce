package com.kodilla.good.patterns.challenges;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderTest {
    Orders orders;
    @BeforeEach
    public void setUp() {
        User user = new User("Andrzej", "Nowak");
        orders = new Orders(user);
        orders.addProduct(1, "Laptop", 2500.5);
        orders.addProduct(2, "Mouse", 25.5);
        orders.addProduct(3, "KeyBoard", 125.5);
    }

    @Test
    void ordersCalculatedTest() {
        double result = orders.calculatePrice();
        assertEquals(2651.5, result);
    }
}
