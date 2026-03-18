package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class OrderController {

    @GetMapping("/test")
    public String test() {
        return "Backend Running ✅";
    }

    @PostMapping("/order")
    public String order(@RequestBody String data) {
        System.out.println("Order: " + data);
        return "Order placed successfully 🚀";
    }

    @PostMapping("/cancel")
    public String cancel(@RequestBody String data) {
        return "Order cancelled";
    }
}
