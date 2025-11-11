package nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nt.entity.User;
import nt.repo.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private final UserRepository repo;

	public UserController(UserRepository repo) {
		this.repo = repo;
	}
	
	@GetMapping
	public List<User> getAllUser(){
		return repo.findAll();
	}
	
	@PostMapping
	public User createUser(@RequestBody User u) {
		return repo.save(u);
	}
}
