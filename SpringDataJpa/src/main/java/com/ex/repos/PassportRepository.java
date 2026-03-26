package com.ex.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Integer> {

}
