package com.yuvraj.dream_shops.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yuvraj.dream_shops.model.User;


public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    User findByEmail(String email);
}
