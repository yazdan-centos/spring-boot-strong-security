package com.yazdan.spring_boot_strong_security.repository;


import com.yazdan.spring_boot_strong_security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}

