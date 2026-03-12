package com.ecommerce.controller;

import com.ecommerce.dto.ProductDto;
import com.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }

    @GetMapping("/products")
    public ResponseEntity<Page<ProductDto>> list(@RequestParam(defaultValue = "") String search,
                                                 @RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int size,
                                                 @RequestParam(defaultValue = "id") String sortBy) {
        return ResponseEntity.ok(productService.getProducts(search, page, size, sortBy));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDto> byId(@PathVariable Long id) { return ResponseEntity.ok(productService.getById(id)); }

    @PostMapping("/admin/products")
    public ResponseEntity<ProductDto> create(@Valid @RequestBody ProductDto dto) { return ResponseEntity.ok(productService.create(dto)); }

    @PutMapping("/admin/products/{id}")
    public ResponseEntity<ProductDto> update(@PathVariable Long id, @Valid @RequestBody ProductDto dto) { return ResponseEntity.ok(productService.update(id, dto)); }

    @DeleteMapping("/admin/products/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { productService.delete(id); return ResponseEntity.noContent().build(); }
}
