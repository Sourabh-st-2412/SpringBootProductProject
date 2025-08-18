package com.ProductManagementSystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
	
	public ResponseEntity<ResponseStructure<List<Product>>> findAll(){
		List<Product> productsList = dao.findAll();
		ResponseStructure<List<Product>> rs = new ResponseStructure<>();
		if(!productsList.isEmpty()) {
			rs.setData(productsList);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Success");
			rs.setStatusCode(HttpStatus.ACCEPTED.value());
			return new ResponseEntity<ResponseStructure<List<Product>>>(rs, HttpStatus.ACCEPTED);
		}
		else {
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Failure, Does not contain data");
			rs.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
			return new ResponseEntity<>(rs, HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	

	
	public ResponseEntity<ResponseStructure<Product>> findById(int id){
		Optional<Product> option = dao.findById(id);
		ResponseStructure<Product> rs = new ResponseStructure<Product>();
		if(option.isPresent()) {
			rs.setData(option.get());
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Fetched");
			rs.setStatusCode(HttpStatus.FOUND.value());
			return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.FOUND);
		}
		else {
			rs.setData(option.get());
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Id Not Found");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Product>> updateProduct(Product p){
		Optional<Product> option = dao.findById(p.getId());
		ResponseStructure<Product> rs = new ResponseStructure<Product>();
		if(option.isPresent()) {
			dao.updateProduct(p);
			rs.setData(p);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Update Success");
			rs.setStatusCode(HttpStatus.FOUND.value());
			ResponseEntity<ResponseStructure<Product>> re = new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.FOUND);
			return re;
		}
		else {
			rs.setData(p);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Id Not Found");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.NOT_FOUND);
		}
	}
}
