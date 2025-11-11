package nit.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import nit.kafka.TransferProducer;
import nit.model.TransferEvent;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
public class TransferController {

	private final TransferProducer producer;
	
	@PostMapping
	public String transfer(@RequestParam Long fromId,@RequestParam Long toId,@RequestParam BigDecimal amount) {
		TransferEvent event=TransferEvent.builder()
				.fromAccountId(fromId)
				.toAccountId(toId)
				.amount(amount)
				.status("COMPLETED")
				.build();
		producer.send(event);
		return "Transfer Event Published to Kafka!";
		
	}
}
