package com.example.hostelManagement.controller;

import com.example.hostelManagement.entity.Hostel;
import com.example.hostelManagement.services.Hostelservices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200/") // if using Angular
public class HostelController {

    @Autowired
    private Hostelservices hostelservice;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Hostel Management System!";
    }

    @PostMapping("/save")
    public String save_hostel(@RequestBody Hostel hostel) {
        return hostelservice.save_hostel(hostel);
    }

    @DeleteMapping("/del/{id}")
    public String del_hostel(@PathVariable long id) {
        return hostelservice.del_hostel(id);
    }


}
