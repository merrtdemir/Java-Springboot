package com.example.demo.entities.concretes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Entity
@Table(name = "customers") 
@AllArgsConstructor 
@NoArgsConstructor 

public class Customer {
   
   @Id 
   @Column(name = "customer_id") 
   private String customerId;

   @Column(name = "company_name") 
   private String companyName;

   @Column(name = "contact_name") 
   private String contactName;

   @Column(name = "contact_title") 
   private String contactTitle;
   


}
