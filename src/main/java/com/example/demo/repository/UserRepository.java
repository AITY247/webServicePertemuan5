package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByName(String name);

    @Query("""
            SELECT u
            FROM User u
            WHERE LOWER(u.email)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<User> findByEmailContaining(@Param("keyword") String keyword);
}