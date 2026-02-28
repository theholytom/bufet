package cz.cvut.fel.nss.bufetcore.orderservice.controllers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.NewOrderRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderDto;
import cz.cvut.fel.nss.bufetcore.orderservice.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/test")
    public String test() {
        return "Je to taaaam. Tahle zprava jde z Order Controlleru, pres Notification Controller a pak pres Eureku do API Gateway.";
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createOrder(@RequestBody NewOrderRequest newOrderRequest) {
        try {
            return ResponseEntity.ok().body(orderService.createOrder(newOrderRequest));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // TODO - this method returns all orders by id, not only user specific
    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getOrder(@PathVariable int id) {
        try {
            return ResponseEntity.ok().body(orderService.get(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // TODO - this method returns all orders, not only user specific
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllOrders() {
        try {
            return ResponseEntity.ok().body(orderService.getAll());
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // TODO - this method deletes all orders by id, not only user specific
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id) {
        try {
            orderService.delete(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // TODO - this method cancels all orders by id, not only user specific
    @PutMapping(path = "/{id}")
    public ResponseEntity<?> cancelOrder(@PathVariable int id) {
        try {
            orderService.cancel(id);
            return ResponseEntity.ok().body("canceled order with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<?> pickUpOrder(@PathVariable int id) {
        try {
            orderService.pickUp(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
