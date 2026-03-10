package com.suraj.crudapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.crudapp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
    
}