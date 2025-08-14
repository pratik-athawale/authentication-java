package com.example.jwtdemo.dao;

import com.example.jwtdemo.model.JWTUserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserInfoRepository extends JpaRepository<JWTUserInfo, Integer> {
    Optional<JWTUserInfo> findByName(String username);
}

