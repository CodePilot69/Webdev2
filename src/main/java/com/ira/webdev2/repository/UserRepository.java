package com.ira.webdev2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ira.webdev2.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {}