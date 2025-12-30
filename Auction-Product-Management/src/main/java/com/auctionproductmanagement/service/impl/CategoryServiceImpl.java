package com.auctionproductmanagement.service.impl;

import com.auctionproductmanagement.entity.Category;
import com.auctionproductmanagement.repository.CategoryRepository;
import com.auctionproductmanagement.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Iterable<Category> findAll() {
        return categoryRepository.findAll();
    }
}

