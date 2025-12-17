package com.supplier_ms.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Integer> {

    @Query("SELECT o FROM Order o WHERE o.orderDate = ?1")
    List<Order> findByOrderDate(LocalDate orderDate);

    @Query("SELECT o FROM Order o WHERE o.supplierId = ?1")
    List<Order> findBySupplierId(int supplierId);


}
