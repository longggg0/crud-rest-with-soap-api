package com.example.task02.service;

import com.example.task02.dto.requestDTO.ProductRequestDTO;
import com.example.task02.dto.responseDTO.ProductResponseDTO;

import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO requestDTO);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO);

    ProductResponseDTO getProductBy(Long id);

    List<ProductResponseDTO> getAllProduct();

    void deleteProduct(Long id );

}
