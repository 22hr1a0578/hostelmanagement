package com.example.hostelManagement.services;

import com.example.hostelManagement.entity.Hostel;
import com.example.hostelManagement.rep.HostelRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Hostelservices {
    @Autowired
    HostelRep hostel_rep;
    public List<Hostel>getAll(){
        return hostel_rep.findAll();
    }
    public String save_hostel(Hostel hostel){
        hostel_rep.save(hostel);
        return "data saved";
    }
    public String del_hostel(Long id){
        hostel_rep.deleteById(id);
        return "deleted";
    }

}
