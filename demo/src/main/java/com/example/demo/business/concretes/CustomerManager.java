package com.example.demo.business.concretes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.business.abstracts.CustomerService;
import com.example.demo.core.utilities.result.DataResult;
import com.example.demo.core.utilities.result.ErrorResult;
import com.example.demo.core.utilities.result.Result;
import com.example.demo.core.utilities.result.SuccessDataResult;
import com.example.demo.core.utilities.result.SuccessResult;
import com.example.demo.dataAccess.abstracts.CustomerDao;
import com.example.demo.entities.concretes.Customer;

@Service 
public class CustomerManager implements CustomerService {

   private CustomerDao customerDao;
   @Autowired    
   public CustomerManager(CustomerDao customerDao){
      super();
      this.customerDao=customerDao;
   };

   @Override
   public DataResult<List<Customer>> getAll() {

      return new SuccessDataResult<>(
         this.customerDao.findAll(),"Müşteri Listesi Getirildi"
      );  
      
   }

   @Override
   public Result add(Customer customer) {
      
      if(customer.getContactName() == null || customer.getContactName().isBlank()){

         return new ErrorResult("Müşteri adı boş olamaz!");
      }


      this.customerDao.save(customer);
    return new SuccessDataResult<Customer>(customer,  "Müşteri Eklendi");


   }

   @Override
   public Result delete(String id) {
      
      this.customerDao.deleteById(id);
      return new SuccessResult("Müşteri Silindi");



   }

}
