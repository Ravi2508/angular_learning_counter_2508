package com.kafka.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;

import com.kafka.demo.serailzable.OrderSummarySerializer;
import com.kafka.pojo.Order;

@Configuration
public class KafkaProducerConfig {
	@Bean
	public NewTopic orderEventsTopic() {
		System.out.println("hits here ");
		return TopicBuilder.name("order-events").build();
	}

	@Bean
	public KafkaTemplate<String, Order> customSerializerKafkaTemplate(KafkaProperties kafkaProperties) {

		// Start with all producer properties from application.properties
		Map<String, Object> props = new HashMap<>(kafkaProperties.buildProducerProperties());

		// Override ONLY the value serializer - everything else stays the same
		props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, OrderSummarySerializer.class);

		DefaultKafkaProducerFactory<String, Order> factory = new DefaultKafkaProducerFactory<>(props);

		return new KafkaTemplate<>(factory);
	}
//	@Bean
//    public NewTopic orderEventsTopic1() {
//        return TopicBuilder.name("order-events")
//                // If not provided here, defaults will be picked from controller/broker properties
//                .partitions(3)
//                .replicas(2)
//                
//                // Keep messages for 7 days (7 * 24 * 60 * 60 * 1000 ms = 604,800,000)
//                .config(TopicConfig.RETENTION_MS_CONFIG, "604800000")
//                
//                // Delete old segments when retention period or size limit is reached
//                .config(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE)
//                
//                // Minimum number of replicas that must acknowledge a write for it to be successful
//                .config(TopicConfig.MIN_IN_SYNC_REPLICAS_CONFIG, "2")
//                
//                // Maximum size of a single log segment file (1GB)
//                .config(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824")
//                
//                .build();
//    }

}
