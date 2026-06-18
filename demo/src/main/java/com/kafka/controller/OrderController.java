package com.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.pojo.Order;
import com.kafka.service.OrderProducerService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	OrderProducerService orderProducerService;

	@PostMapping("/with-key")
	public ResponseEntity<String> sendWithKey(@RequestBody Order order) {
		orderProducerService.sendWithKey(order);
		return ResponseEntity.accepted().body("Order created and event published!");
	}

	@PostMapping("/with-no-key")
	public ResponseEntity<String> sendWithoutKey(@RequestBody Order order) {
		orderProducerService.sendWithoutKey(order);
		return ResponseEntity.accepted().body("Order created and event published!");
	}
}
