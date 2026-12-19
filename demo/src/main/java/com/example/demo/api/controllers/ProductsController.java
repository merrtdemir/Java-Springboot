package com.example.demo.api.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.demo.entities.concretes.Product;
import com.example.demo.business.abstracts.ProductService;
import com.example.demo.core.utilities.result.Result;

import com.example.demo.core.utilities.result.DataResult;


@RestController
@RequestMapping("/api/products") 
public class ProductsController {
  
   private ProductService productService;

   @Autowired 
   public ProductsController(ProductService productService) {
      this.productService = productService;
   }


   @GetMapping("/getall") 
  public DataResult<List<Product>> getAll() {
      return this.productService.getAll();
   }
   
   @PostMapping("/add") 
   public Result add (@RequestBody Product product){
      return this.productService.add(product);
   }

   @DeleteMapping("/delete")
      public Result delete(@RequestParam  int id){
         return this.productService.delete(id);
   }

 @GetMapping("/getByProductName")

      public DataResult<Product> getByProductName(@RequestParam String productName){
      return this.productService.getByProductName(productName);
      
   }

   @GetMapping("/getByProductNameAndCategoryId")
   
            public DataResult<Product> getByProductNameAndCategory_CategoryId(@RequestParam String productName, @RequestParam int categoryId){

               return this.productService.getByProductNameAndCategory_CategoryId(productName,categoryId);

             }
   

   @GetMapping("/getByProductNameOrCategoryId")
   
            public DataResult<List<Product>> getByProductNameOrCategory_CategoryId(@RequestParam String productName, @RequestParam int categoryId){

               return this.productService.getByProductNameOrCategory_CategoryId(productName,categoryId);

             }

      @GetMapping("/getByCategoryIdIn")

         public DataResult<List<Product>> getByCategory_CategoryIdIn(@RequestParam List<Integer> categories){

            return this.productService.getByCategory_CategoryIdIn(categories);

      }


      @GetMapping("/getByProductNameContains")
      
      public DataResult<List<Product>> getByProductNameContains(@RequestParam String productName){
         return this.productService.getByProductNameContains(productName);
      }

      @GetMapping("/getByProductNameStartsWith")
     
      public  DataResult<List<Product>> getByProductNameStartsWith(@RequestParam String productName){

         return this.productService.getByProductNameStartsWith(productName);
      }
      
      
      





}
   
 
   






 
   
   

   



