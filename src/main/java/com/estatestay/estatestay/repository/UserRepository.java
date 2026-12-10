package com.estatestay.estatestay.repository;

import java.util.Optional;
import java.util.UUID;

import com.estatestay.estatestay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface UserRepository extends JpaRepository<User,UUID> {
    
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
} 
