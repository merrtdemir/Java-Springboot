package com.example.demo.entities.concretes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="categories")

/* İlişkisel db one category many products one to many ilişkisi*/

public class Category {

   @Id
   @Column(name = "category_id")
   private int categoryId;

   @Column(name = "category_name")
   private String categoryName;
   
   @JsonIgnore
   @ToString.Exclude
   @EqualsAndHashCode.Exclude
   @OneToMany(mappedBy = "category")
   private List<Product> products;






}
