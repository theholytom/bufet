package cz.cvut.fel.nss.bufetcore.orderservice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/test")
    public String test() {
        return "Testing from OrderController";
    }
}
