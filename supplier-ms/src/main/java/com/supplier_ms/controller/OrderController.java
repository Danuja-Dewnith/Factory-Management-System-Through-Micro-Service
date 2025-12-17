package com.supplier_ms.controller;

import com.supplier_ms.data.Order;
import com.supplier_ms.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/suppliers/{supplierId}/orders")
    public Order createOrderForSupplier(@PathVariable int supplierId, @RequestBody Order order) {
        return orderService.createOrderForSupplier(supplierId, order);
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    public Order getOrderById(@PathVariable int id) {
        return orderService.getOrderById(id);
    }


    // Search by order date
    @GetMapping(path = "/orders", params = {"orderDate"})
    public List<Order> searchOrdersByDate(@RequestParam String orderDate) {
        return orderService.getOrdersByOrderDate(LocalDate.parse(orderDate));
    }

    // Search by supplier ID
    @GetMapping(path = "/orders", params = {"supplierId"})
    public List<Order> searchOrdersBySupplierId(@RequestParam int supplierId) {
        return orderService.getOrdersBySupplierId(supplierId);
    }


    @PutMapping("/orders")
    public Order updateOrder(@RequestBody Order order) {
        return orderService.updateOrder(order);
    }

    @DeleteMapping("/orders/{id}")
    public void deleteOrder(@PathVariable int id) {
        orderService.deleteOrderById(id);
    }
}
