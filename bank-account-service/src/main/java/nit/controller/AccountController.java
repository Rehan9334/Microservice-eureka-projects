package nit.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import nit.entity.Account;
import nit.service.AccountService;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

	private final AccountService service;
	
	@PostMapping
	public Account create( @RequestParam String ownerName,@RequestParam BigDecimal balance) {
		return service.create(ownerName, balance);
	}
	
	@GetMapping("/{id}")
	public Account get(@PathVariable Long id) {
		return service.get(id);
	}
	
	public void update(@PathVariable Long id,@RequestParam BigDecimal amount) {
		service.updateBalance(id, amount);
	}
}
