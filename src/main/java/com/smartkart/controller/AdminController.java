package com.smartkart.controller;

import com.smartkart.repository.ProductRepository;
import com.smartkart.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public AdminController(ProductRepository productRepository,
                           OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute("totalProducts",
                productRepository.count());

        model.addAttribute("totalOrders",
                orderRepository.count());

        return "admin";
    }
}