package com.nour.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nour.demo.entities.User;

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByEmailAndPassword(String email,String password);
}
