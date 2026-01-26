package com.example.demo.rest;

import com.example.demo.common.DeliveryService;
import com.example.demo.common.DeliveryTracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private DeliveryService FoodDeliveredBy;
    private DeliveryTracker tracker;

    @Autowired
    public OrderController(DeliveryTracker foodTrack){
        tracker = foodTrack;
    }

    @GetMapping("/order")
    public String getOrderBy() {
        return tracker.track();
    }

}
