package com.staff_ms.controller;

import com.staff_ms.data.Staff;
import com.staff_ms.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class StaffController {

    @Autowired
    private StaffService staffservice;
    //get all staff
    @GetMapping(path = "/staff")
    public List<Staff> getAllStaff(){
        return staffservice.getAllStaff();
    }
    //create staff
    @PostMapping(path = "/staff")
    public Staff createStaff(@RequestBody Staff staff){
        return staffservice.createStaff(staff);
    }
    //update staff
    @PutMapping(path = "/staff")
    public Staff updateStaff(@RequestBody Staff staff) {
        return staffservice.updateStaff(staff);
    }
    //delete staff by id
    @DeleteMapping(path = "/staff/{id}")
    public Staff deletePayment(@PathVariable int id){
        return staffservice.deleteStaff(id);
    }
    //search staff by staff id
    @GetMapping(path = "/staff",params = {"s_id"})
    public List<Staff> searchStaff(@RequestParam int s_id){
        return staffservice.searchStaff(s_id);
    }
    //search staff by role
    @GetMapping(path = "/staff",params = {"role"})
    public List<Staff> searchStaffByRole(@RequestParam String role){
        return staffservice.searchStaffByRole(role);
    }
    //search staff by name
    @GetMapping(path = "/staff",params = {"name"})
    public List<Staff> searchStaffByName(@RequestParam String name){
        return staffservice.searchStaffByName(name);
    }
    //search staff by name and role
    @GetMapping(path = "/staff",params = {"name","role"} )
    public List<Staff> searchStaffByAll(@RequestParam String name, @RequestParam String role){
        return staffservice.searchStaffByAll(name,role);
    }

    // Get a single staff by ID
    @GetMapping(path = "/staff/{id}")
    public Staff getStaffById(@PathVariable int id) {
        return staffservice.getStaffById(id);
    }



}
