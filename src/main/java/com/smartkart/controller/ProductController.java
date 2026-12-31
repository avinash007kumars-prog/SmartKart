
package com.smartkart.controller;

import com.smartkart.entity.Product;
import com.smartkart.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public String searchProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            Model model) {

        List<Product> products;

        if (category != null && !category.trim().isEmpty()) {

            products = productRepository.findByCategoryIgnoreCase(category);

        } else if (keyword != null && !keyword.trim().isEmpty()) {

            products = productRepository
                    .findByNameContainingIgnoreCase(keyword);

        } else {

            products = productRepository.findAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);

        return "products";
    }
}

