package com.example.demo.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SwiggyDeliveryService implements DeliveryService {
    @Override
    public String deliveryOrder() {
        return "Ordered delivered by Swiggy";
    }

    @PostConstruct
    public void getMessage() {
        System.out.println("Service Initialized by Swiggyy");
    }

    @PreDestroy
    public void getDestructed() {
        System.out.println("Destroyed By swiggy");
    }
}
