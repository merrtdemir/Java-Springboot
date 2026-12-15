package com.example.demo.business.abstracts;

import java.util.List;

import com.example.demo.core.utilities.result.DataResult;
import com.example.demo.core.utilities.result.Result;
import com.example.demo.entities.concretes.Customer;

public interface CustomerService {

   DataResult<List<Customer>> getAll();
   Result add(Customer customer);
   Result delete(String id);



}
