package com.nielvid.booking.service;

import com.nielvid.booking.model.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderService {

    Mono<Order> placeOrder(Order order);

    Mono<Order> getOrderById(String id);

    Flux<Order> getAllOrders();
    Flux<Order> getOrdersByProductId(String productId);
    Mono<Void> deleteOrderById(String id);
    Mono<Order> updateOrderStatus(String id, String status);
    Flux<Order> streamOrdersUpdate(String status); // for real-time updates
}
