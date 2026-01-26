package com.example.demo.common;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ZomatoDeliveryService implements DeliveryService {
    @Override
    public String deliveryOrder() {
        return "Order delivered by Zomoto";
    }
}
