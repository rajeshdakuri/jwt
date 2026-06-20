package com.example.jwt.Repository;

import com.example.jwt.Entity.UserTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<UserTest, Integer> {
    Optional<UserTest> findByName(String username);
}
