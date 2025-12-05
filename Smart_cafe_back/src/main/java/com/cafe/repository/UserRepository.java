package com.cafe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cafe.entites.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
