package com.nt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.User;
import com.nt.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository repo;

	public UserService(UserRepository repo) {
		
		this.repo = repo;
	}
	
	public List<User> getAllUsers(){
	return repo.findAll();
	}
	
	public User getUser(Long id) {
		return repo.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
		
	}
	
	public User createUser(User user) {
		return repo.save(user);
	}
	
	public User updateUser(Long id, User userDetails) {
		User existing=getUser(id);
		existing.setName(userDetails.getName());
		existing.setEmail(userDetails.getEmail());
		existing.setPhone(userDetails.getPhone());
		return repo.save(existing);
	}
	
	public void deleteUser(Long id) {
		 repo.deleteById(id);
	}
}
