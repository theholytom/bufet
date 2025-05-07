package cz.cvut.fel.nss.bufetcore.orderservice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/test")
    public String test() {
        return "Je to taaaam. Tahle zprava jde z Order Controlleru, pres Notification Controller a pak pres Eureku do API Gateway.";
    }
}
