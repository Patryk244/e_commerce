package com.kodilla.good.patterns.challenges;

import java.util.HashMap;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository {
    private Map<Integer, Orders> orders = new HashMap<>();
    private int nextId = 1;

    @Override
    public void saveOrder(Orders order) {
        orders.put(nextId, order);
        System.out.println("Order saved with ID: " + nextId +
                " for user: " + order.getUser().getUsername());
        nextId++;
    }

    public Orders getOrderById(int id) {
        return orders.get(id);
    }

    public Map<Integer, Orders> getOrders() {
        return orders;
    }

}