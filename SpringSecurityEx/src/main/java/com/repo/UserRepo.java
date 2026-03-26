package com.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Users;

public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUsername(String username);

}
