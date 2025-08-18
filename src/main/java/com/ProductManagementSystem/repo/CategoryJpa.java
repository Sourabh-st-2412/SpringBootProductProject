package com.ProductManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProductManagementSystem.entity.Category;

public interface CategoryJpa extends JpaRepository<Category, Integer> {

}
