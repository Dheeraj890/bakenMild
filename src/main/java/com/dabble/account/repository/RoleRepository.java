package com.dabble.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dabble.account.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{
}
