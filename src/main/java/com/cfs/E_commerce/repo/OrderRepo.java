package com.cfs.E_commerce.repo;

import com.cfs.E_commerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cfs.E_commerce.model.Orders;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface OrderRepo extends JpaRepository<Orders,Long> {


        @Query("""
    SELECT DISTINCT o
    FROM Orders o
    JOIN FETCH o.user
    JOIN FETCH o.orderItems oi
    JOIN FETCH oi.product
    WHERE o.user.id = :userId
    """)
        List<Orders> findOrdersByUserId(@Param("userId") Long userId);
    }



