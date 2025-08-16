package com.ProductManagementSystem.dao;

import java.util.List;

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
}
