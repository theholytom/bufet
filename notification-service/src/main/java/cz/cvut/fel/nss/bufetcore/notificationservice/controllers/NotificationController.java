package cz.cvut.fel.nss.bufetcore.notificationservice.controllers;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController(value = "notification")
@RequestMapping("/notifications")
public class NotificationController {
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public NotificationController(DiscoveryClient discoveryClient, RestClient.Builder restClientBuilder) {
        this.discoveryClient = discoveryClient;
        restClient = restClientBuilder.build();
    }

    @GetMapping("/helloEureka")
    @CircuitBreaker(name = "orderService", fallbackMethod = "fallbackResponse")
    public String helloWorld() {
        var instances = discoveryClient.getInstances("order-service");
        if (instances.isEmpty()) {
            throw new IllegalStateException("No instances of order-service found");
        }
        ServiceInstance serviceInstance = instances.getFirst();
        return restClient.get()
                .uri(serviceInstance.getUri() + "/orders/test")
                .retrieve()
                .body(String.class);
    }


    public String fallbackResponse(Throwable t) {
        return "Order service is currently unavailable.";
    }
}
