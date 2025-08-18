package com.ProductManagementSystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProductManagementSystem.dao.CategoryDao;
import com.ProductManagementSystem.entity.Category;
import com.ProductManagementSystem.util.ResponseStructure;

@Service
public class CategoryService {

	@Autowired
	CategoryDao dao;
	
	public ResponseEntity<ResponseStructure<Category>> insertCategory(Category c){
		dao.insertCategory(c);
		ResponseStructure<Category> rs = new ResponseStructure<Category>();
		rs.setData(c);
		rs.setDate(LocalDateTime.now());
		rs.setMessage("Inserted");
		rs.setStatusCode(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.ACCEPTED);
	}
	
	public ResponseEntity<ResponseStructure<List<Category>>> listAll(){
		ResponseStructure<List<Category>> rs = new ResponseStructure<>();
		List<Category> categoryList = dao.findAll();
		if(!categoryList.isEmpty()) {
			dao.findAll();
			rs.setData(categoryList);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Fetched");
			rs.setStatusCode(HttpStatus.FOUND.value());
			return new ResponseEntity<ResponseStructure<List<Category>>>(rs, HttpStatus.FOUND);
		}
		else {
			rs.setData(null);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("No Data Found");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Category>> findById(int id){
		ResponseStructure<Category> rs = new ResponseStructure<Category>();
		rs.setDate(LocalDateTime.now());
		Optional<Category> option = dao.findById(id);
		if(option.isPresent()) {
			dao.findById(id);
			rs.setData(option.get());
			rs.setMessage("Fetched");
			rs.setStatusCode(HttpStatus.FOUND.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.FOUND);
		}
		else {
			rs.setData(null);
			rs.setMessage("Id Not Found");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Category>> updateCategory(Category c){
		ResponseStructure<Category> rs = new ResponseStructure<Category>();
		Optional<Category> option = dao.findById(c.getId());
		if(option.isPresent()) {
			dao.updateCategory(c);
			rs.setData(c);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Updated Successfully");
			rs.setStatusCode(HttpStatus.ACCEPTED.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.ACCEPTED);
		}
		else {
			rs.setData(null);
			rs.setDate(LocalDateTime.now());
			rs.setMessage("Id Not Available");
			rs.setStatusCode(HttpStatus.NOT_MODIFIED.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.NOT_MODIFIED);
		}
	}
	
	public ResponseEntity<ResponseStructure<Category>> deleteById(int id){
		ResponseStructure<Category> rs = new ResponseStructure<Category>();
		rs.setDate(LocalDateTime.now());
		Optional<Category> option = dao.findById(id);
		if(option.isPresent()) {
			dao.deleteById(id);
			rs.setData(null);
			rs.setMessage("Record with id "+id+" Deleted Successfully");
			rs.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.OK);
		}
		else {
			rs.setData(null);
			rs.setMessage("Id not Found");
			rs.setStatusCode(HttpStatus.EXPECTATION_FAILED.value());
			return new ResponseEntity<ResponseStructure<Category>>(rs, HttpStatus.EXPECTATION_FAILED);
		}
	}
}
