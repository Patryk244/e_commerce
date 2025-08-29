package com.kodilla.good.patterns.challenges;

import java.util.HashMap;

public class OrderService {
    PaymentProcessor paymentProcessor;
    NotificationService notificationService;
    OrderRepository orderRepository;

    public OrderService(PaymentProcessor paymentProcessor,
                        NotificationService notificationService,
                        OrderRepository orderRepository) {
        this.paymentProcessor = paymentProcessor;
        this.notificationService = notificationService;
        this.orderRepository = orderRepository;
    }

    public void createOrder(Orders order, int amount) {
        double total = order.calculatePrice();
        if (paymentProcessor.processPayment(amount, total)) {
            orderRepository.saveOrder(order);
            notificationService.sendNotification(order.getUser(),
                    "Your order has been placed successfully. Total: " + total);
        } else {
            System.out.println("Payment failed. Order not created.");
        }
    }
}
