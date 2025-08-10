package com.barry.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barry.produits.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{
	public Role findByRole(String role);
}
