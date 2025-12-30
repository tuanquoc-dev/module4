package com.auctionproductmanagement.service.impl;

import com.auctionproductmanagement.entity.Product;
import com.auctionproductmanagement.repository.CategoryRepository;
import com.auctionproductmanagement.repository.ProductRepository;
import com.auctionproductmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.util.Optional;
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // 1. Tìm kiếm theo tên sản phẩm
    @Override
    public Page<Product> findByNameContaining(String name, Pageable pageable) {
        return productRepository.findByNameContaining(name, pageable);
    }

    // 2. Tìm kiếm theo loại sản phẩm
    @Override
    public Page<Product> findByCategory_Id(Long categoryId, Pageable pageable) {
        return productRepository.findByCategory_Id(categoryId, pageable);
    }

    // 3. Tìm kiếm theo giá bắt đầu
    @Override
    public Page<Product> findByPriceGreaterThanEqual(Long price, Pageable pageable) {
        return productRepository.findByPriceGreaterThanEqual(price, pageable);
    }

    // 4. Tìm kiếm theo TÊN + LOẠI + GIÁ
    @Override
    public Page<Product> findByNameContainingAndCategory_IdAndPriceGreaterThanEqual(
            String name,
            Long categoryId,
            Long price,
            Pageable pageable) {

        return productRepository
                .findByNameContainingAndCategory_IdAndPriceGreaterThanEqual(
                        name, categoryId, price, pageable);
    }

    @Override
    public Iterable<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public void save(Product product) {
        productRepository.save(product);
    }

    @Override
    public void remove(Long id) {
        productRepository.deleteById(id);
    }
}
