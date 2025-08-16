package com.ProductManagementSystem.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProductManagementSystem.dao.ProductDao;
import com.ProductManagementSystem.entity.Product;
import com.ProductManagementSystem.util.ResponseStructure;

@Service
public class ProductService {

	@Autowired
	ProductDao dao;
	
	public ResponseEntity<ResponseStructure<Product>> insertProduct(Product p) {
		dao.insertProduct(p);
		ResponseStructure<Product> rs = new ResponseStructure<Product>();
		rs.setData(p);
		rs.setMessage("Inserted");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.ACCEPTED);
	}
	
	
}
