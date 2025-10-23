package com.nielvid.booking.service.impl;

import com.nielvid.booking.model.Order;
import com.nielvid.booking.repository.OrderRepository;
import com.nielvid.booking.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.Duration;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    private final Sinks.Many<Order> orderUpdateSink = Sinks.many().multicast().onBackpressureBuffer();

    @Override
    public Mono<Order> placeOrder(Order order) {
        order.setId(UUID.randomUUID().toString());
        order.setStatus("PENDING");
        return orderRepository.save(order)
                .doOnNext(savedOrder -> orderUpdateSink.tryEmitNext(savedOrder));
    }

    @Override
    public Mono<Order> getOrderById(String id) {
        return orderRepository.findById(id);
    }

    @Override
    public Flux<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Flux<Order> getOrdersByProductId(String productId) {
        return orderRepository.findByProductId(productId);
    }

    @Override
    public Mono<Void> deleteOrderById(String id) {
        return orderRepository.deleteById(id);
    }

    @Override
    public Mono<Order> updateOrderStatus(String id, String status) {
        return orderRepository.findById(id)
                .flatMap(order -> {
                    order.setStatus(status);
                    return orderRepository.save(order);
                })
                .doOnNext(updatedOrder -> orderUpdateSink.tryEmitNext(updatedOrder));
    }

    @Override
    public Flux<Order> streamOrdersUpdate(String status) {
        return Flux.interval(Duration.ofSeconds(2)).flatMap(tick->{
            Order order = new Order();
            order.setId(UUID.randomUUID().toString());
            order.setStatus(getRandomStatus());
            order.setProductId("Product" + (tick%3 +1));
            order.setQuantity((int) (Math.random() *5) + 1);

            return Mono.just(order);
        }).log();
    }

    private String getRandomStatus(){
        String[] status  = {"PENDING", "COMPLETED", "SHIPPED", "CANCELLED"};
        int randomIndex = (int) (Math.random() * status.length);
        return status[randomIndex];

    }
}

