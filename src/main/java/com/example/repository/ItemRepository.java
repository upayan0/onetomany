package com.example.repository;

import com.example.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<OrderItems,Integer> {
}