package com.supplier_ms.service;

import com.supplier_ms.data.Supplier;
import com.supplier_ms.data.SupplierRepository;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supRepo;

    public Supplier createSupplier(Supplier sup){

        return supRepo.save(sup);
    }

    public List<Supplier> getAllSuppliers(){
        return supRepo.findAll();
    }

    public Supplier getSupplierbyId(int id) {
        Optional<Supplier> sup = supRepo.findById(id);
        if (sup.isPresent()) {
            return sup.get();
        }
        return null;
    }
    public List<Supplier> searchByEmail(String email) {
        return supRepo.findByEmail(email);
    }

    public List<Supplier> searchByName(String Name) {
        return supRepo.findByName(Name);
    }

    public List<Supplier> searchByNameAndCompanyName(String name, String companyName) {
        return supRepo.findByNameAndCompanyName(name, companyName);
    }

    public Supplier updateSupplier(Supplier sup) {
        return supRepo.save(sup);
    }

    public void deleteSupplierById(int id){
        supRepo.deleteById(id);
    }
}
