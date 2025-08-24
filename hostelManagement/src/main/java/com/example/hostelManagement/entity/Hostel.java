package com.example.hostelManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Hostel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String name;
    private int Total_fee;
    private int Bal_fee;
    private int Paid_fee;

    public Hostel() {
    }

    public Hostel(long id, String name, int total_fee, int bal_fee, int paid_fee) {
        this.id = id;
        this.name = name;
        Total_fee = total_fee;
        Bal_fee = bal_fee;
        Paid_fee = paid_fee;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotal_fee() {
        return Total_fee;
    }

    public void setTotal_fee(int total_fee) {
        Total_fee = total_fee;
    }

    public int getBal_fee() {
        return Bal_fee;
    }

    public void setBal_fee(int bal_fee) {
        Bal_fee = bal_fee;
    }

    public int getPaid_fee() {
        return Paid_fee;
    }

    public void setPaid_fee(int paid_fee) {
        Paid_fee = paid_fee;
    }
}
