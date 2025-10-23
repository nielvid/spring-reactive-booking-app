package com.nielvid.booking.controller;

import com.nielvid.booking.model.Order;
import com.nielvid.booking.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public Mono<Order> placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Order>> getOrderById(@PathVariable String id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Flux<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/product/{productId}")
    public Flux<Order> getOrdersByProductId(@PathVariable String productId) {
        return orderService.getOrdersByProductId(productId);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteOrderById(@PathVariable String id) {
        return orderService.deleteOrderById(id);
    }

    @PutMapping("/{id}/status")
    public Mono<Order> updateOrderStatus(@PathVariable String id, @RequestParam String status) {
        return orderService.updateOrderStatus(id, status);
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Order> streamOrdersUpdate(@RequestParam(required = false) String status) {
        return orderService.streamOrdersUpdate(status);
    }
}
