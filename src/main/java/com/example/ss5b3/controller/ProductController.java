package com.example.ss5b3.controller;

import com.example.ss5b3.model.dto.response.ApiDataResponse;
import com.example.ss5b3.model.entity.Product;
import com.example.ss5b3.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAllProducts() {
        List<Product> products = productRepository.findAll();

        ApiDataResponse<List<Product>> response = ApiDataResponse.<List<Product>>builder()
                .success(true)
                .message("Lấy danh sách sản phẩm thành công")
                .data(products)
                .httpStatus(HttpStatus.OK)
                .build();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    ApiDataResponse<Product> response = ApiDataResponse.<Product>builder()
                            .success(true)
                            .message("Tìm thấy sản phẩm có ID: " + id)
                            .data(product)
                            .httpStatus(HttpStatus.OK)
                            .build();
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiDataResponse<Product> response = ApiDataResponse.<Product>builder()
                            .success(false)
                            .message("Không tìm thấy sản phẩm có ID: " + id)
                            .data(null)
                            .httpStatus(HttpStatus.NOT_FOUND)
                            .build();
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    // 3. POST /products : Thêm mới sản phẩm
    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> createProduct( @RequestBody Product product) {
        Product savedProduct = productRepository.save(product);

        ApiDataResponse<Product> response = ApiDataResponse.<Product>builder()
                .success(true)
                .message("Thêm mới sản phẩm thành công")
                .data(savedProduct)
                .httpStatus(HttpStatus.CREATED)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
