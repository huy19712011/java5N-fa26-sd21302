package com.example.java5nfa26sd21302.service;

import com.example.java5nfa26sd21302.entity.Product;
import com.example.java5nfa26sd21302.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    public void saveProduct(@Valid Product product) {

        productRepository.save(product);
    }

    public Page<Product> findPaginated(int pageNo, int pageSide, String sortField, String sortDir) {


        return productRepository.findAll(PageRequest.of(pageNo - 1, pageSide, Sort.by(Sort.Direction.fromString(sortDir), sortField)));
    }
}

