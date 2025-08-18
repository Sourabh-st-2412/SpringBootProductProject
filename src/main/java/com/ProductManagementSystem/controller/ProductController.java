package com.ProductManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ProductManagementSystem.entity.Product;
import com.ProductManagementSystem.service.ProductService;
import com.ProductManagementSystem.util.ResponseStructure;

@RequestMapping("/product")
@RestController
public class ProductController {

	@Autowired
	ProductService service;
	
	@PostMapping("/insertProduct")
	public ResponseEntity<ResponseStructure<Product>> insertProduct(@RequestBody Product p){
		return service.insertProduct(p);
	}
	
	@GetMapping("/listAllProduct")
	public ResponseEntity<ResponseStructure<List<Product>>> listAllProducts(){
		return service.findAll();
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<ResponseStructure<Product>> findById(@PathVariable int id){
		return service.findById(id);
	}
	
	@PostMapping("/updateProduct")
	public ResponseEntity<ResponseStructure<Product>> updateProduct(@RequestBody Product p){
		return service.updateProduct(p);
	}
}
