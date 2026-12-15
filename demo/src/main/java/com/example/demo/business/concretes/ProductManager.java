package com.example.demo.business.concretes;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.core.utilities.result.DataResult;
import com.example.demo.core.utilities.result.Result;
import com.example.demo.core.utilities.result.SuccessDataResult;
import com.example.demo.business.abstracts.ProductService;
import com.example.demo.dataAccess.abstracts.ProductDao;
import com.example.demo.entities.concretes.Product;



@Service
public class ProductManager implements ProductService {

   private ProductDao productDao;
   
   @Autowired
   public ProductManager(ProductDao productDao) {
      super();
      this.productDao = productDao;
   }

   @Override
   public DataResult<List<Product>> getAll() {
      
    return new SuccessDataResult< List<Product>>
    (this.productDao.findAll(), "Data Listelendi");
   }

   @Override
   public Result add(Product product) {
       this.productDao.save(product);
      return new SuccessDataResult<Product>(product, "Ürün Eklendi");
     
   }

   @Override
   public Result delete(int id) {
      this.productDao.deleteById(id);
      return new SuccessDataResult<Product>(null, "Ürün Silindi");
   }

   @Override
   public DataResult<Product> getByProductName(String productName) {
      return new SuccessDataResult<Product>(
         this.productDao.getByProductName(productName), "Ürün İsme Göre getirildi"
      );
   }

   @Override
   public DataResult<Product> getByProductNameAndCategory_CategoryId(String productName, int categoryId) {
      return new SuccessDataResult<Product>(
         this.productDao.getByProductNameAndCategory_CategoryId(productName, categoryId), "Ürün İsme ve Kategoriye Göre getirildi"
      );
   }

   @Override
   public DataResult<List<Product>> getByProductNameOrCategory_CategoryId(String productName, int categoryId) {
      return new SuccessDataResult<List<Product>>(
         this.productDao.getByProductNameOrCategory_CategoryId(productName, categoryId), "Ürün İsme veya Kategoriye Göre getirildi"
      );
   }

   @Override
   public DataResult<List<Product>> getByCategory_CategoryIdIn(List<Integer> categories) {
      return new SuccessDataResult<List<Product>>(
         this.productDao.getByCategory_CategoryIdIn(categories), "Data Listelendi"
      );
   }

   @Override
   public DataResult<List<Product>> getByProductNameContains(String productName) {
      return new SuccessDataResult<List<Product>>(
         this.productDao.getByProductNameContains(productName), "Data Listelendi"
      );
   }

   @Override
   public DataResult<List<Product>> getByProductNameStartsWith(String productName) {
      return new SuccessDataResult<List<Product>>(
         this.productDao.getByProductNameStartsWith(productName), "Data Listelendi"
      );
   }

  
}
