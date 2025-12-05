package com.cafe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cafe.entites.Order;
import com.cafe.entites.OrderItem;
import com.cafe.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // Place order from frontend object
    @Override
    public Order placeOrder(Order order) {
        return orderRepository.save(order);
    }

    // Place order using userId + items (Your second method)
    @Override
    public Order placeOrder(Long userId, List<OrderItem> items) {
        Order order = new Order();
        order.setUserId(userId);
        order.setItems(items);
        order.setStatus("PLACED");

        double total = 0;
        for (OrderItem item : items) {
            item.setOrder(order);
            total += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    // Get order by ID
    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    // Get all orders for a user
    @Override
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findAll()
                .stream()
                .filter(o -> o.getUserId().equals(userId))
                .toList();
    }

    // Get all orders (admin)
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Update order status
    @Override
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return null;

        order.setStatus(status);
        return orderRepository.save(order);
    }

    // Cancel order
    @Override
    public String cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return "Order not found";

        order.setStatus("CANCELLED");
        orderRepository.save(order);
        return "Order cancelled";
    }

    // Delete order (Admin)
    @Override
    public String deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
        return "Order deleted";
    }
}
