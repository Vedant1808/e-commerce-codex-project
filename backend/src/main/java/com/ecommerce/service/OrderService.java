package com.ecommerce.service;

import com.ecommerce.dto.OrderStatusUpdateRequest;
import com.ecommerce.entity.Order;
import java.util.List;

public interface OrderService {
    Order createOrder(String userEmail);
    List<Order> getUserOrders(String userEmail);
    List<Order> getAllOrders();
    Order updateStatus(OrderStatusUpdateRequest request);
}
