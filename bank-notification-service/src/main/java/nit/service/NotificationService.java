package nit.service;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.stereotype.Service;

import io.github.resilience4j.retry.annotation.Retry;
import nit.model.TransferEvent;

@Service
public class NotificationService {

	private final AtomicBoolean firstFail=new AtomicBoolean(true);
	
	@Retry(name = "notifyRetry", fallbackMethod = "fallback")
    public void sendNotification(TransferEvent event) throws IOException {
        if (firstFail.getAndSet(false)) {
            throw new IOException("Simulated failure in Notification Service");
        }
        System.out.println("Notification Sent for " + event.getToAccountId());
    }

    public void fallback(TransferEvent event, Throwable ex) {
        System.err.println(" Fallback triggered for event: " + event + " | Reason: " + ex.getMessage());
    }
}
