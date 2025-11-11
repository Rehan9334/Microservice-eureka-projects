package nit.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import nit.entity.Account;
import nit.repository.AccountRepository;

@Service
public class AccountService {

	private final AccountRepository repo;

	public AccountService(AccountRepository repo) {
		this.repo = repo;
	}
	
	@Transactional
	public Account create(String ownerName,BigDecimal balance) {
		Account account=new Account();
		account.setOwnerName(ownerName);
		account.setBalance(balance);
		return repo.save(account);
	}
	
	public Account get(Long id) {
		return repo.findById(id).orElseThrow(()->new RuntimeException("Account not found:"));
	}
	
	@Transactional
	public void updateBalance(Long id, BigDecimal delta) {
		Account account=get(id);
		account.setBalance(account.getBalance().add(delta));
		repo.save(account);
	}
	
}
