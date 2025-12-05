package com.cafe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cafe.entites.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
