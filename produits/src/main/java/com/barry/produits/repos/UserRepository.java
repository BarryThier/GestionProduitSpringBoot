package com.barry.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barry.produits.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{
	public User findByUsername(String username);
}
