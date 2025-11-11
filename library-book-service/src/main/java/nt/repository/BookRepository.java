package nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import nt.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
