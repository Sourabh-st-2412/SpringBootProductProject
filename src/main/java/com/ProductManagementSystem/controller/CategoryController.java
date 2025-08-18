package com.ProductManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ProductManagementSystem.entity.Category;
import com.ProductManagementSystem.service.CategoryService;
import com.ProductManagementSystem.util.ResponseStructure;

@RequestMapping("/category")
@RestController
public class CategoryController {

	@Autowired
	CategoryService service;
	
	@PostMapping("/insertCategory")
	public ResponseEntity<ResponseStructure<Category>> insertCategory(@RequestBody Category c) {
		return service.insertCategory(c);
	}
	
	@GetMapping("/listAll")
	public ResponseEntity<ResponseStructure<List<Category>>> listAll(){
		return service.listAll();
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<ResponseStructure<Category>> findById(@PathVariable int id){
		return service.findById(id);
	}
	
	@PostMapping("/updateCategory")
	public ResponseEntity<ResponseStructure<Category>> updateCategory(@RequestBody Category c){
		return service.updateCategory(c);
	}
	
	@DeleteMapping("deleteById/{id}")
	public ResponseEntity<ResponseStructure<Category>> deleteById(@PathVariable int id){
		return service.deleteById(id);
	}
}
