package com.example.task02.mapper;

import com.example.task02.dto.requestDTO.ProductRequestDTO;
import com.example.task02.dto.responseDTO.ProductResponseDTO;
import com.example.task02.entity.ProductEnitity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductEnitity toProductEntity(ProductRequestDTO requestDTO);

    ProductResponseDTO toProductResponseDTO(ProductEnitity productEnitity);

    List<ProductResponseDTO> toProductResponsedtos(List<ProductEnitity> productEnitities);

    void updateEntityFromRequestDTO(
            ProductRequestDTO requestDTO,
            @MappingTarget ProductEnitity productEntity

    );

}
