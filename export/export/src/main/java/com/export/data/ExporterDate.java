package com.export.data;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "exporter")
public class ExporterDate
{
    @Id
    @Column(name = "exporter_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int  exporter_id;

    @Column(name = "exporter_name")
    private  String exporter_name;

    @Column(name="exporter_email")
    private String exporter_email;

    @Column(name="pid")
    private int pid;

    @Column(name="quantity")
    private int quantity;

    @Column(name="total_amount")
    private double total_amount;

    @Column(name="export_date")
    private Date export_date;

    @Column(name="status")
    private String status ;


    public int getExporter_id() {
        return exporter_id;
    }

    public void setExporter_id(int exporter_id) {
        this.exporter_id = exporter_id;
    }

    public String getExporter_name() {
        return exporter_name;
    }

    public void setExporter_name(String exporter_name) {
        this.exporter_name = exporter_name;
    }

    public String getExporter_email() {
        return exporter_email;
    }

    public void setExporter_email(String exporter_email) {
        this.exporter_email = exporter_email;
    }

    public int getProduct_id() {
        return pid;
    }

    public void setProduct_id(int pid) {
        this.pid = pid;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public Date getExport_date() {
        return export_date;
    }

    public void setExport_date(Date export_date) {
        this.export_date = export_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
