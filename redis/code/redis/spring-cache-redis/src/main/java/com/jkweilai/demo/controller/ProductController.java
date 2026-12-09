package com.jkweilai.demo.controller;

import com.jkweilai.demo.entity.Product;
import com.jkweilai.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/product")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping
    public Product modifyProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
    }

    @DeleteMapping("/{id}")
    public boolean removeById(@PathVariable Long id) {
        return productService.removeProductById(id);
    }
}
