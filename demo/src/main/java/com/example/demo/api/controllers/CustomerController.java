package com.example.demo.api.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.business.abstracts.CustomerService;
import com.example.demo.core.utilities.result.DataResult;
import com.example.demo.core.utilities.result.Result;
import com.example.demo.entities.concretes.Customer;

import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/api/customers")
public class CustomerController {


   private CustomerService customerService;


   public CustomerController(CustomerService customerService){

      this.customerService=customerService;
};


@GetMapping("/getcustomers")
public DataResult<List<Customer>> getAll(){
   return this.customerService.getAll();  
};

@PostMapping ("/add")
public Result add (@RequestBody Customer customer ){

   return this.customerService.add(customer);
}

@DeleteMapping ("/delete")
public Result delete (@RequestParam String id ){
   return this.customerService.delete(id);
}


}







