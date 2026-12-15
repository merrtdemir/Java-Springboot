package com.example.demo.dataAccess.abstracts;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entities.concretes.Customer;

public interface CustomerDao extends JpaRepository <Customer, String> {

}
