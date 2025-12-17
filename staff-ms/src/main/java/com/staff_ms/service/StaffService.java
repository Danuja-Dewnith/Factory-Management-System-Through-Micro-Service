package com.staff_ms.service;

import com.staff_ms.data.Staff;
import com.staff_ms.data.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository staffRepo;
//get all staff
    public List<Staff> getAllStaff(){
        return staffRepo.findAll();
    }

    // Create staff with auto OT rate
    public Staff createStaff(Staff staff) {
        // Check if email already exists
        Optional<Staff> existing = staffRepo.findByEmail(staff.getEmail());
        if (existing.isPresent()) {
            throw new RuntimeException("Email already exists: " + staff.getEmail());
        }

        // Set OT rate based on role
        double otRate = getOtRateByRole(staff.getRole());
        staff.setOt_rate(otRate);

        // Set join date if not provided
        if (staff.getJoin_date() == null) {
            staff.setJoin_date(new Date());
        }

        return staffRepo.save(staff);
    }


    // Auto OT rate based on role
    private double getOtRateByRole(String role) {
        if (role == null) return 0.0;

        switch (role.toLowerCase()) {
            case "manager":
                return 500.0;
            case "technician":
                return 200.0;
            case "clerk":
                return 150.0;
            case "driver":
                return 100.0;
            default:
                return 50.0; // default for unrecognized roles
        }
    }

    public Staff updateStaff(Staff staff) {
        if (staffRepo.existsById(staff.getS_id())) {
            return staffRepo.save(staff);
        } else {
            throw new RuntimeException("Staff not found");
        }
    }

    public Staff  deleteStaff(int id){
        Optional<Staff> staffOptional =staffRepo.findById(id);
        if(staffOptional.isPresent()){
            Staff staff = staffOptional.get();
            staffRepo.deleteById(id);
            return staff;
        }
        return null;
    }
    //search staff by staff id
    public List<Staff> searchStaff(int s_id) {
        return staffRepo.searchStaff(s_id);
    }
    //search staff by role
    public List<Staff> searchStaffByRole(String role) {
        return staffRepo.searchStaffByRole(role);
    }
    //search staff by name
    public List<Staff> searchStaffByName(String name) {
        return staffRepo.searchStaffByName(name);
    }
    //search staff by name and role
    public List<Staff> searchStaffByAll(String name,String role){
        return staffRepo.searchStaffByAll(name,role);
    }

    public Staff getStaffById(int id) {
        return staffRepo.findById(id).orElse(null);
    }


}
