package com.notification.notification_service.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

	@KafkaListener(topics="${kafak.topic.name}", groupId = ("${spring.kafka.consumer.group-id}"))
    public void listenMessgae(ConsumerRecord<String, String> record) {
		System.out.println("Message: "+record.value());
	}


}
