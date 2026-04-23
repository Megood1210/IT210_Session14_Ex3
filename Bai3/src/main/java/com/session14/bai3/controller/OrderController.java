package com.session14.bai3.controller;

import com.session14.bai3.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {
    private final OrderService service = new OrderService();

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/buy")
    public String buy(@RequestParam Long productId, @RequestParam int quantity, Model model) {

        String result = service.buyProduct(productId, quantity);
        model.addAttribute("msg", result);

        return "index";
    }
}