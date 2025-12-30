package com.auctionproductmanagement.service;

import com.auctionproductmanagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ProductService extends IGenerateService<Product> {
    // 1. Tìm kiếm theo tên sản phẩm
    Page<Product> findByNameContaining(String name, Pageable pageable);

    // 2. Tìm kiếm theo loại sản phẩm
    Page<Product> findByCategory_Id(Long categoryId, Pageable pageable);

    // 3. Tìm kiếm theo giá bắt đầu
    Page<Product> findByPriceGreaterThanEqual(Long price, Pageable pageable);

    // 4. Tìm kiếm theo TÊN + LOẠI + GIÁ
    Page<Product> findByNameContainingAndCategory_IdAndPriceGreaterThanEqual(
            String name,
            Long categoryId,
            Long price,
            Pageable pageable
    );
}

