package com.ecommerce.serviceImpl;

import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.Product;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.ProductService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Page<ProductDto> getProducts(String search, int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Product> products = (search == null || search.isBlank()) ? productRepository.findAll(pageable) : productRepository.findByNameContainingIgnoreCase(search, pageable);
        return products.map(this::toDto);
    }

    @Override public ProductDto getById(Long id) { return toDto(getEntity(id)); }

    @Override
    public ProductDto create(ProductDto dto) {
        Product product = toEntity(dto);
        return toDto(productRepository.save(product));
    }

    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Product existing = getEntity(id);
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setStock(dto.getStock());
        existing.setImageUrl(dto.getImageUrl());
        if (dto.getCategoryId() != null) existing.setCategory(categoryRepository.findById(dto.getCategoryId()).orElse(null));
        return toDto(productRepository.save(existing));
    }

    @Override public void delete(Long id) { productRepository.delete(getEntity(id)); }

    private Product getEntity(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private ProductDto toDto(Product p) {
        ProductDto d = new ProductDto();
        d.setId(p.getId()); d.setName(p.getName()); d.setDescription(p.getDescription()); d.setPrice(p.getPrice());
        d.setStock(p.getStock()); d.setImageUrl(p.getImageUrl());
        d.setCategoryId(p.getCategory() != null ? p.getCategory().getId() : null);
        return d;
    }

    private Product toEntity(ProductDto d) {
        Product p = Product.builder().name(d.getName()).description(d.getDescription()).price(d.getPrice()).stock(d.getStock()).imageUrl(d.getImageUrl()).build();
        if (d.getCategoryId() != null) p.setCategory(categoryRepository.findById(d.getCategoryId()).orElse(null));
        return p;
    }
}
