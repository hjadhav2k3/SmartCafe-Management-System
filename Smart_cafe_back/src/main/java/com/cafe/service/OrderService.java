package com.cafe.service;

import java.util.List;

import com.cafe.entites.Order;
import com.cafe.entites.OrderItem;

public interface OrderService {

    // Create / Place an order
    Order placeOrder(Long userId, List<OrderItem> items);

    // Get order by ID
    Order getOrderById(Long orderId);

    // Get all orders for a specific user
    List<Order> getOrdersByUser(Long userId);

    // Get all orders (Admin use)
    List<Order> getAllOrders();

    // Update order status (PLACED, PREPARING, READY, DELIVERED)
    Order updateOrderStatus(Long orderId, String status);

    // Cancel an order
    String cancelOrder(Long orderId);

    // Delete order (Admin)
    String deleteOrder(Long orderId);

	Order placeOrder(Order order);


}
