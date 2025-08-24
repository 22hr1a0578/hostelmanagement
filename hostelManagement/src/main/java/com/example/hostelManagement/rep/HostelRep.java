package com.example.hostelManagement.rep;

import com.example.hostelManagement.entity.Hostel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostelRep extends JpaRepository<Hostel,Long> {
}
