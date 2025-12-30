package com.auctionproductmanagement.repository;

import com.auctionproductmanagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import org.springframework.data.domain.Pageable;


public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    // 1. Tìm kiếm theo tên sản phẩm
    Page<Product> findByNameContaining(
            String name, Pageable pageable
    );

    // 2. Tìm kiếm theo loại sản phẩm
    Page<Product> findByCategory_Id(
            Long categoryId, Pageable pageable
    );

    // 3. Tìm kiếm theo giá bắt đầu
    Page<Product> findByPriceGreaterThanEqual(
            Long price, Pageable pageable
    );

    // 4. Tìm kiếm theo TÊN + LOẠI + GIÁ
    Page<Product> findByNameContainingAndCategory_IdAndPriceGreaterThanEqual(
            String name,
            Long categoryId,
            Long price,
            Pageable pageable
    );
}

