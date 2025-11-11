package nit.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import nit.model.TransferEvent;
import nit.service.NotificationService;

@Component
@RequiredArgsConstructor
public class NotificationListener {

	private final NotificationService service;
	
	@KafkaListener(topics = "transfers", groupId = "notification-group")
    public void consume(TransferEvent event) throws Exception {
        System.out.println("Received transfer event: " + event);
        service.sendNotification(event);
    }
}
