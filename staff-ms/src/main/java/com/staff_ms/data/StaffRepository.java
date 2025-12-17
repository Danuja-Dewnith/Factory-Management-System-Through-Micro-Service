package com.staff_ms.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff,Integer> {
    Optional<Staff> findByEmail(String email);


    //search staff by staff id
    @Query("SELECT d FROM Staff d WHERE d.s_id = ?1")
    public List<Staff> searchStaff(int oid) ;
    //search staff by role
    @Query("SELECT l FROM Staff l WHERE l.role = ?1")
    public List<Staff> searchStaffByRole(String role) ;
    //search staff by name
    @Query("SELECT l FROM Staff l WHERE l.name = ?1")
    public List<Staff> searchStaffByName(String name) ;
    @Query("select s from Staff s where s.name=?1 AND s.role=?2 ")
    public List<Staff> searchStaffByAll(String name,String role);


}
