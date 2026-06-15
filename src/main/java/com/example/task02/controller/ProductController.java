package com.example.task02.controller;


import com.example.task02.dto.requestDTO.ProductRequestDTO;
import com.example.task02.dto.responseDTO.ProductResponseDTO;
import com.example.task02.mapper.ProductMapper;
import com.example.task02.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @GetMapping("/{id}")
    ProductResponseDTO getProductById(@PathVariable Long id){

        return productService.getProductBy(id);

    }

    @PutMapping("/{id}")
    ProductResponseDTO updateProduct(@PathVariable Long id , @RequestBody ProductRequestDTO requestDTO){

        ProductResponseDTO responseDTO = productService.updateProduct(id, requestDTO);

        return responseDTO;

    }

    @GetMapping
    List<ProductResponseDTO> getAllProduct(){
        return productService.getAllProduct();
    }

    @DeleteMapping("/{id}")
    void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @PostMapping
    ProductResponseDTO createProduct(@RequestBody ProductRequestDTO requestDTO){

        ProductResponseDTO responseDTO = productService.createProduct(requestDTO);
        return responseDTO;

    }

}
