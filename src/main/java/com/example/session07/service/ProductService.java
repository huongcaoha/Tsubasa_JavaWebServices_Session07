package com.example.session07.service;

import com.example.session07.model.dto.ProductDTO;
import com.example.session07.model.entity.Product;
import com.example.session07.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(long id) {
        return productRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Product not found"));
    }

    public Product save(ProductDTO productDTO) {
        Product product = convertProductDTOToProduct(productDTO);
        try {
            return productRepository.save(product);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Product update(long id, ProductDTO productDTO) {
        Product product = findById(id);
        if (product != null) {
            Product updatedProduct = convertProductDTOToProduct(productDTO);
            updatedProduct.setId(id);
            try {
                return productRepository.save(updatedProduct);
            }catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }else {
            return null;
        }
    }

    public boolean deleteById(long id) {
        Product product = findById(id);
        if (product != null) {
            try {
                productRepository.delete(product);
                return true;
            }catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }else {
            return false;
        }
    }

    public Product convertProductDTOToProduct(ProductDTO productDTO) {
        return Product
                .builder()
                .description(productDTO.getDescription())
                .name(productDTO.getName())
                .price(productDTO.getPrice())
                .stock(productDTO.getStock())
                .build();
    }
}
