package com.ira.webdev2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ira.webdev2.entity.CustomerOrder;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {}