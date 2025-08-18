package com.ProductManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ProductManagementSystem.entity.Category;
import com.ProductManagementSystem.repo.CategoryJpa;

@Repository
public class CategoryDao {

	@Autowired
	CategoryJpa jpa;
	
	public Category insertCategory(Category c) {
		return jpa.save(c);
	}
	
	public List<Category> findAll(){
		return jpa.findAll();
	}
	
	public Optional<Category> findById(int id) {
		return jpa.findById(id);
	}
	
	public Category updateCategory(Category c) {
		return jpa.save(c);
	}
	
	public String deleteById(int id) {
		jpa.deleteById(id);
		return "Deleted record of id "+id;
	}
}
