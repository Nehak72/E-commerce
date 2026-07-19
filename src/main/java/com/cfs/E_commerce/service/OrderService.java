package com.cfs.E_commerce.service;


import com.cfs.E_commerce.dto.OrderDto;
import com.cfs.E_commerce.dto.OrderItemDto;
import com.cfs.E_commerce.model.Orders;
import com.cfs.E_commerce.model.OrderItem;
import com.cfs.E_commerce.model.Product;
import com.cfs.E_commerce.model.User;
import com.cfs.E_commerce.repo.OrderRepo;
import com.cfs.E_commerce.repo.ProductRepo;
import com.cfs.E_commerce.repo.UserRepo;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;

    public OrderDto placeOrder(Long userId, Map<Long,Integer> productQuantities) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Orders order = new Orders();
        order.setUser(user);
        order.setOrderDate(new Date());
        order.setStatus("Pending");

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;

        for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {

            Product product = productRepo.findById(entry.getKey())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            totalAmount += product.getPrice() * entry.getValue();

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(entry.getValue());

            orderItems.add(item);
        }

        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);

        Orders savedOrder = orderRepo.save(order);

        return convertToDto(savedOrder);
    }
    public List<OrderDto> getAllOrders() {

        List<Orders> orders = orderRepo.findAll();

        return orders.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    private OrderDto convertToDto(Orders orders) {

        String userName = "";
        String email = "";

        if (orders.getUser() != null) {
            userName = orders.getUser().getName();
            email = orders.getUser().getEmail();
        }

        List<OrderItemDto> orderItems = orders.getOrderItems().stream()
                .map(item -> new OrderItemDto(
                        item.getProduct().getName(),
                        item.getProduct().getPrice(),
                        item.getQuantity()
                )).collect(Collectors.toList());

        return new OrderDto(
                orders.getId(),
                orders.getTotalAmount(),
                orders.getStatus(),
                orders.getOrderDate(),
                userName,
                email,
                orderItems
        );

    }
        public OrderDto cancelOrder(Long orderId) {
            Orders order = orderRepo.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            if (!order.getStatus().equals("Pending")) {
                throw new RuntimeException("Order cannot be cancelled");
            }

            order.setStatus("Cancelled");
            orderRepo.save(order);

            return convertToDto(order);
        }

    public List<OrderDto> getOrderByUser(Long userId) {

        List<Orders> ordersList = orderRepo.findOrdersByUserId(userId);

        System.out.println("USER ID = " + userId);
        System.out.println("ORDERS SIZE = " + ordersList.size());

        return ordersList.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }




}
