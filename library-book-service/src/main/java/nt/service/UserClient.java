package nt.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import nt.dto.UserDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class UserClient {

    private final RestTemplate restTemplate;

    @CircuitBreaker(name = "userServiceClient", fallbackMethod = "getUserFallback")
    @Retry(name = "userServiceClient")
    public UserDTO getUserById(Long userId) {
        return restTemplate.getForObject(
                "http://library-user-service/library/api/users/" + userId,
                UserDTO.class);
    }

    private UserDTO getUserFallback(Long userId, Throwable t) {
        UserDTO fallback = new UserDTO();
        fallback.setId(userId);
        fallback.setName("Unknown User (Fallback)");
        fallback.setEmail("N/A");
        fallback.setMemberShipType("N/A");
        return fallback;
    }
}
