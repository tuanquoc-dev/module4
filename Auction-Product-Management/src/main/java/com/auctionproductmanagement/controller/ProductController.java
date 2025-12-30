package com.auctionproductmanagement.controller;

import com.auctionproductmanagement.entity.Product;
import com.auctionproductmanagement.service.CategoryService;
import com.auctionproductmanagement.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;

import java.util.Optional;

@RestController
@RequestMapping("products")
@CrossOrigin("*")
public class ProductController {
    @Autowired
    private  ProductService productService;
    @Autowired
    private  CategoryService categoryService;

    // ================== CREATE ==================
    @PostMapping("")
    public ResponseEntity<String> create(@RequestBody Product product) {
        productService.save(product);
        ResponseEntity<String> res = new ResponseEntity<>("Add successfully", HttpStatus.OK);
        return res;
    }

    // ================== FIND ALL ==================
    @GetMapping("")
    public ResponseEntity<Iterable<Product>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    // ================== GET ONE ==================
    @GetMapping("{id}")
    public ResponseEntity<Product> getOne(@PathVariable(name = "id") Long id){
        Optional<Product> product = productService.findById(id);
        ResponseEntity<Product> res = new ResponseEntity<>(product.get(), HttpStatus.OK);
        return res;
    }

    // ================== UPDATE ==================
    @PutMapping("{id}")
    public ResponseEntity<String> update(@PathVariable(name = "id") Long id, @RequestBody Product product) {
        product.setId(id);
        productService.save(product);
        ResponseEntity<String> res = new ResponseEntity<>("Update successfully", HttpStatus.OK);
        return res;
    }

    // ================== DELETE ==================
    @DeleteMapping("{id}")
    public ResponseEntity<String> delete(@PathVariable(name = "id") Long id){
        productService.remove(id);
        ResponseEntity<String> res = new ResponseEntity<>("Delete successfully", HttpStatus.OK);
        return res;
    }

    @PostMapping("/delete-multiple")
    public ResponseEntity<Void> deleteMultiple(@RequestBody Iterable<Long> ids) {
        for (Long id : ids) {
            productService.remove(id);
        }
        return ResponseEntity.ok().build();
    }



    // ==================================================
    // ================== SEARCH API ====================
    // ==================================================

    /**
     * SEARCH THEO:
     * - tên sản phẩm
     * - loại sản phẩm
     * - giá bắt đầu
     * - kết hợp tất cả
     * + phân trang (5 sản phẩm / trang)
     */
    @GetMapping("/search")
    public ResponseEntity<Page<Product>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long price,
            @RequestParam(defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 5);
        Page<Product> result;

        if (name != null && !name.isEmpty()
                && categoryId != null
                && price != null) {

            result = productService
                    .findByNameContainingAndCategory_IdAndPriceGreaterThanEqual(
                            name, categoryId, price, pageable);

        } else if (name != null && !name.isEmpty()) {

            result = productService.findByNameContaining(name, pageable);

        } else if (categoryId != null) {

            result = productService.findByCategory_Id(categoryId, pageable);

        } else if (price != null) {

            result = productService.findByPriceGreaterThanEqual(price, pageable);

        } else {

            // Không nhập điều kiện → trả về tất cả có phân trang
            result = productService.findByNameContaining("", pageable);
        }

        return ResponseEntity.ok(result);
    }

}

