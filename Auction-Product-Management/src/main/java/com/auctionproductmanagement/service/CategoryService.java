package com.auctionproductmanagement.service;

import com.auctionproductmanagement.entity.Category;

public interface CategoryService {
    Iterable<Category> findAll();
}
