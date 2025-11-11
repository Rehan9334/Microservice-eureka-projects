package nt.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import nt.dto.UserDTO;
import nt.entity.Book;
import nt.repository.BookRepository;
import nt.service.UserClient;

@RestController
@RequestMapping("/library/api/books")
@RequiredArgsConstructor
public class BookController {
  
	private final BookRepository bookRepository;
	private final UserClient userClient;
	
	@GetMapping
	private List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	@GetMapping("/user-check/{userId}")
	public ResponseEntity<?> checkUser(@PathVariable Long userId) {
	    UserDTO user = userClient.getUserById(userId);
	    return ResponseEntity.ok(user);}
	
	@PostMapping
	private Book addBook(@RequestBody Book book) {
		return bookRepository.save(book);
	}
	
	@GetMapping("/{id}")
	public Book getBook(@PathVariable Long id) {
		return bookRepository.findById(id).orElseThrow();
	}
	
	@DeleteMapping("{id}")
	public void deleteBook(@PathVariable Long id) {
		bookRepository.deleteById(id);
	}
}
