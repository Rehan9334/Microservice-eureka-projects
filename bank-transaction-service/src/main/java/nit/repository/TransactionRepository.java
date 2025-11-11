package nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import nit.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}
