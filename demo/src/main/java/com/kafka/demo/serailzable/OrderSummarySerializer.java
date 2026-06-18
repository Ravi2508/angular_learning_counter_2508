package com.kafka.demo.serailzable;

import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;

import com.kafka.pojo.Order;

import tools.jackson.databind.ObjectMapper;

public class OrderSummarySerializer implements Serializer<Order> {
	private final ObjectMapper objectMapper;

	public OrderSummarySerializer() {
		this.objectMapper = new ObjectMapper();
	}

	@Override
	public byte[] serialize(String topic, Order order) {
        if (order == null) {
            return null; // Correct: Kafka uses null byte arrays to represent deleted data (tombstones)
        }

        try {
            // Build a map with only the filtered payload fields
            Map<String, Object> summary = new LinkedHashMap<>();
            summary.put("orderId", order.getOrderId());
            summary.put("productId", order.getProductId());

            return objectMapper.writeValueAsBytes(summary);

        } catch (Exception e) {
            // Log it so you know exactly which order failed
           // log.error("Failed to serialize order summary for topic: {}", topic, e);
            // Throw a Kafka-native exception to stop the pipeline safely
            throw new SerializationException("Error serializing Order payload to JSON summary", e);
        }
    }
}
