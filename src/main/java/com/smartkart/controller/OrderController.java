
package com.smartkart.controller;

import com.smartkart.entity.Order;
import com.smartkart.service.OrderService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place-order")
    @ResponseBody
    public String placeOrder(@RequestBody Order order) {

        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Payment: " + order.getPaymentMethod());
        System.out.println("Total Amount: " + order.getTotalAmount());

        orderService.saveOrder(order);

        return "Order placed successfully!";
    }

    @GetMapping("/my-orders")
    public String myOrders(Model model, Principal principal) {

        List<Order> orders =
                orderService.getOrdersByEmail(principal.getName());

        model.addAttribute("orders", orders);

        return "my-orders";
    }
}


