package com.example.task02.service.imp;

import com.example.task02.dto.requestDTO.ProductRequestDTO;
import com.example.task02.dto.responseDTO.ProductResponseDTO;
import com.example.task02.entity.ProductEnitity;
import com.example.task02.mapper.ProductMapper;
import com.example.task02.repository.ProductRepo;
import com.example.task02.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductMapper productMapper;
    private final ProductRepo productRepo;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {

        ProductEnitity productEnitity = productMapper.toProductEntity(requestDTO);
        ProductEnitity savedProduct = productRepo.save(productEnitity);

        return productMapper.toProductResponseDTO(savedProduct);

    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        ProductEnitity productEnitity = productRepo.findById(id)
                .orElseThrow(()-> new RuntimeException(
                        "Product not found ID : " + id
                ));
        //update data from request to entity
        productMapper.updateEntityFromRequestDTO(requestDTO, productEnitity);
        ProductEnitity savedProduct = productRepo.save(productEnitity);
        return productMapper.toProductResponseDTO(savedProduct);

    }

    @Override
    public ProductResponseDTO getProductBy(Long id) {
        ProductEnitity productEnitity = productRepo.findById(id)
                .orElseThrow(()-> new RuntimeException(
                        "Product not found ID : " + id
                ));
        return productMapper.toProductResponseDTO(productEnitity);
    }

    @Override
    public List<ProductResponseDTO> getAllProduct() {
        List<ProductEnitity> productEnitities = productRepo.findAll();
        return productMapper.toProductResponsedtos(productEnitities);
    }

    @Override
    public void deleteProduct(Long id) {
        ProductEnitity enitity = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found ID : " + id
                ));
        productRepo.delete(enitity);
    }
}
