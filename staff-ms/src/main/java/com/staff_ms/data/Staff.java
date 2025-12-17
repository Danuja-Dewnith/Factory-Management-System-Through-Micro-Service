package com.staff_ms.data;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id")
    private int s_id;//staff id

    @Column(name = "full_name")
    private  String name;//staff name

    @Column(name = "email")
    private  String email;//staff email

    @Column(name = "salary")
    private  double salary;//staff salary

    @Column(name = "ot_rate")
    private  double ot_rate;//over time payment rate

    @Column(name = "role")
    private  String role;//job role

    @Column(name = "phone")
    private  String contact;

    @Column(name = "status")
    private  String status;

    @Column(name = "created_at")
    private Date join_date;//date when start job

    public int getS_id() {
        return s_id;
    }

    public void setS_id(int s_id) {
        this.s_id = s_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getOt_rate() {
        return ot_rate;
    }

    public void setOt_rate(double ot_rate) {
        this.ot_rate = ot_rate;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getJoin_date() {
        return join_date;
    }

    public void setJoin_date(Date join_date) {
        this.join_date = join_date;
    }
}
