package nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import nt.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
