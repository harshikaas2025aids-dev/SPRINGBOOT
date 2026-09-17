package com.harshikaa.springbootapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harshikaa.springbootapp.model.user;

public interface UserRepository extends JpaRepository<user, String> {
    
}
