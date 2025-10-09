package com.first.project.own_project.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProcuderService {
	
    private static final Logger logger = LoggerFactory.getLogger(KafkaProcuderService.class);
	
	@Value("${kafak.topic.name}")
	private String topicName;
	
	private KafkaTemplate<String, String> kafkaTemplate;
	
	public KafkaProcuderService(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void sendMessgae(String message) {
		kafkaTemplate.send(topicName, message);
		
		logger.info("topicName **** "+topicName);
		logger.info("Message **** "+message);
	} 

}
