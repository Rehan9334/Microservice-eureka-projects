package nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import nit.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
