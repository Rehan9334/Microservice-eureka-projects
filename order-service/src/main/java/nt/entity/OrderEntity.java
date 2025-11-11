package nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import nt.dto.UserDTO;

@Data
@Entity
@Table(name="orders")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private Long userId;
	private String item;
	private int quantity;
	private double price;
	
	@Transient  // not saved in DB
    private UserDTO user;  // user info from User Service
	
}
