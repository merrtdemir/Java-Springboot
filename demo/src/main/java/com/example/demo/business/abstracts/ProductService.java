package com.example.demo.business.abstracts;

import java.util.List;
import com.example.demo.entities.concretes.Product;
import com.example.demo.core.utilities.result.DataResult;
import com.example.demo.core.utilities.result.Result;

public interface ProductService {
 
  DataResult<List<Product>> getAll();
  Result add(Product product);
  Result delete(int id);
  DataResult<Product> getByProductName (String productName);
  DataResult<Product> getByProductNameAndCategory_CategoryId(String productName , int categoryId);
  DataResult<List<Product>> getByProductNameOrCategory_CategoryId(String productName, int categoryId);
  DataResult<List<Product>> getByCategory_CategoryIdIn(List<Integer> categories);
  DataResult<List<Product>> getByProductNameContains(String productName);
  DataResult<List<Product>> getByProductNameStartsWith(String productName);
 

   
}
