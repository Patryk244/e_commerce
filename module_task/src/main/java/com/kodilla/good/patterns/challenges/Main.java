package com.kodilla.good.patterns.challenges;


public class Main {
    public static void main(String[] args) {
        User user = new User("Patryk", "Nowak");

        Orders order = new Orders(user);
        order.addProduct(1, "Laptop", 3500);
        order.addProduct(2, "Mouse", 150);

        PaymentProcessor paymentProcessor = new PayPalPaymentProcessor();
        NotificationService notificationService = new SendNotification();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        OrderService orderService = new OrderService(paymentProcessor, notificationService, orderRepository);
        orderService.createOrder(order, 4000);
    }
}
