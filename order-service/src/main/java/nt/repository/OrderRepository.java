package nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nt.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
 List<OrderEntity> findByUserId(Long UserId);
}
