package com.supplier_ms.controller;

import com.supplier_ms.data.Supplier;
import com.supplier_ms.service.SupplierService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping(path = "/suppliers")
    public Supplier createSupplier(@RequestBody Supplier sup){
        return  supplierService.createSupplier(sup);
    }

    @GetMapping(path = "/suppliers")
    public List<Supplier> getAllSuppliers(){
        return supplierService.getAllSuppliers();
    }

    @GetMapping(path = "/suppliers/{id}")
    public Supplier getSupplierbyId(@PathVariable("id") int id) {
        return supplierService.getSupplierbyId(id);
    }

    // Search by email
    @GetMapping(path = "/suppliers", params = {"email"})
    public List<Supplier> searchByEmail(@RequestParam String email) {
        return supplierService.searchByEmail(email);
    }

    // Search by company name
    @GetMapping(path = "/suppliers", params = {"name"})
    public List<Supplier> searchByName(@RequestParam String name) {
        return supplierService.searchByName(name);
    }

    // Search by both email and company name
    @GetMapping(path = "/suppliers", params = {"name", "company_name"})
    public List<Supplier> searchByNameAndCompany(@RequestParam String name, @RequestParam String company_name) {
        return supplierService.searchByNameAndCompanyName(name, company_name);
    }

    @PutMapping(path = "/suppliers")
    public Supplier updateSupplier(@RequestBody Supplier sup) {
        return supplierService.updateSupplier(sup);
    }

    @DeleteMapping(path = "/suppliers/{id}")
    public void deleteSupplier(@PathVariable int id){
        supplierService.deleteSupplierById(id);
    }
}
