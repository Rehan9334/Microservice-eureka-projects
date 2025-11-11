package nt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.RequiredArgsConstructor;
import nt.dto.UserDTO;
import nt.entity.OrderEntity;
import nt.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    // ✅ Fetch all orders
    public List<OrderEntity> getAllOrders() {
        List<OrderEntity> orders = orderRepository.findAll();
        for (OrderEntity order : orders) {
            attachUser(order);
        }
        return orders;
    }

    // ✅ Fetch single order (with user info)
    public OrderEntity getOrderById(Long id) {
        OrderEntity orderEntity = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        attachUser(orderEntity);
        return orderEntity;
    }

    // ✅ Save new order
    public OrderEntity saveOrder(OrderEntity order) {
        return orderRepository.save(order);
    }

    // ✅ Update existing order
    public OrderEntity updateOrder(Long id, OrderEntity orderE) {
        OrderEntity existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setUserId(orderE.getUserId());
        existing.setItem(orderE.getItem());
        existing.setQuantity(orderE.getQuantity());
        existing.setPrice(orderE.getPrice());

        return orderRepository.save(existing);
    }

    // ✅ Delete order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // ✅ Helper method to attach user info from User Service
    private void attachUser(OrderEntity orderEntity) {
        try {
            UserDTO user = webClientBuilder.build()
                    .get()
                    .uri("http://user-service/api/users/" + orderEntity.getUserId())
                    .retrieve()
                    .bodyToMono(UserDTO.class)
                    .block();
            orderEntity.setUser(user);
        } catch (Exception e) {
            System.err.println("⚠️ Failed to fetch user info for order ID " + orderEntity.getId());
        }
    }
}
