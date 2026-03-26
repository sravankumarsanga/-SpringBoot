package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.Users;

public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUserName(String userName);

}