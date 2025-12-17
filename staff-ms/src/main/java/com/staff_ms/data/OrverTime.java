package com.staff_ms.data;

import jakarta.persistence.*;

import java.sql.Time;
import java.util.Date;
@Entity
@Table(name = "overTime")
public class OrverTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ot_id;
    private  int s_id;
    private Date ot_date;
    private  double hours;
    private  double rate;
    private double amount;
    private Time create_time;

    public int getOt_id() {
        return ot_id;
    }

    public void setOt_id(int ot_id) {
        this.ot_id = ot_id;
    }

    public int getS_id() {
        return s_id;
    }

    public void setS_id(int s_id) {
        this.s_id = s_id;
    }

    public Date getOt_date() {
        return ot_date;
    }

    public void setOt_date(Date ot_date) {
        this.ot_date = ot_date;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Time getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Time create_time) {
        this.create_time = create_time;
    }
}
