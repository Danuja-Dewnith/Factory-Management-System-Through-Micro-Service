package com.supplier_ms.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier,Integer> {

    @Query("SELECT s FROM Supplier s WHERE s.email = ?1")
    List<Supplier> findByEmail(String email);

    @Query("SELECT s FROM Supplier s WHERE s.name = ?1")
    List<Supplier> findByName(String Name);

    @Query("SELECT s FROM Supplier s WHERE s.name = ?1 AND s.company_name = ?2")
    List<Supplier> findByNameAndCompanyName(String Name, String companyName);
}
