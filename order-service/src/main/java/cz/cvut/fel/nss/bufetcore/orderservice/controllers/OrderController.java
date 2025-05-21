package cz.cvut.fel.nss.bufetcore.orderservice.controllers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.NewOrderRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/test")
    public String test() {
        return "Je to taaaam. Tahle zprava jde z Order Controlleru, pres Notification Controller a pak pres Eureku do API Gateway.";
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public String createOrder(@RequestBody NewOrderRequest newOrderRequest) {
        return orderService.createOrder(newOrderRequest);
    }
}
