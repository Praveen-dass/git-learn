package com.example.order_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.order_service.Entity.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long>{
    
}
