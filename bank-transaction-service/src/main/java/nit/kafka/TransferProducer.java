package nit.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import nit.model.TransferEvent;

@Component
public class TransferProducer {

	private final KafkaTemplate<String, TransferEvent> kafkaTemplate;
	public static final String TOPIC="transfers";
	public TransferProducer(KafkaTemplate<String, TransferEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void send(TransferEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
	
}
