package service;

import dto.OrderDetails;
import model.Order;
import repository.OrderRepository;

import java.util.List;

public class OrderService {
    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public boolean placeOrder(Order order) {
        return orderRepository.placeOrder(order);
    }

    public List<Order> getBuyMedicine(long userId) {
        return orderRepository.getOrdersByCustomer(userId);
    }

    public List<OrderDetails> getAllOrders() {
        return orderRepository.getAllOrders();
    }
}
