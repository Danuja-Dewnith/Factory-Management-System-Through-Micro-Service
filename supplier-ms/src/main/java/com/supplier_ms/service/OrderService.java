package com.supplier_ms.service;

import com.supplier_ms.data.Order;
import com.supplier_ms.data.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository ordRepo;

    public Order createOrderForSupplier(int supplierId, Order order) {
        order.setSupplierId(supplierId);
        return ordRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return ordRepo.findAll();
    }

    public Order getOrderById(int id) {
        return ordRepo.findById(id).orElse(null);
    }


    public List<Order> getOrdersByOrderDate(LocalDate orderDate) {
        return ordRepo.findByOrderDate(orderDate);
    }

    public List<Order> getOrdersBySupplierId(int supplierId) {
        return ordRepo.findBySupplierId(supplierId);
    }

    public Order updateOrder(Order order) {
        return ordRepo.save(order);
    }

    public void deleteOrderById(int id) {
        ordRepo.deleteById(id);
    }
}
