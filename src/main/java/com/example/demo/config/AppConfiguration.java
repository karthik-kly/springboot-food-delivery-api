package com.example.demo.config;

import com.example.demo.common.DeliveryTracker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean
    public DeliveryTracker deliveryTracking() {
        return new DeliveryTracker();
    }

}
