package com.ProductManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ProductManagementSystem.entity.Product;
import com.ProductManagementSystem.repo.ProductJpa;

@Repository
public class ProductDao {

	@Autowired
	ProductJpa jpa;
	
	public Product insertProduct(Product p) {
		return jpa.save(p);
	}
	
	public List<Product> findAll(){
		return jpa.findAll();
	}
	
	public String updateProduct(Product p) {
		jpa.save(p);
		return "Update Success "+p.getId()+" "+p.getName()+" "+p.getPrice()+" "+p.getQuantity();
	}
	
	public Optional<Product> findById(int id){
		return jpa.findById(id);
	}
	
}
