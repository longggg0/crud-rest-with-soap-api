package com.example.task02.client;

import com.example.task02.dto.requestDTO.ProductRequestDTO;
import com.example.task02.dto.responseDTO.ProductResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductRestClient {
    private final RestClient restClient;

    //getAll
    public List<ProductResponseDTO> getAllProduct(){
        return restClient.get()
                .uri("/api/product")
                .retrieve()
                .body(new org.springframework.core.ParameterizedTypeReference<List<ProductResponseDTO>>(){});
    }

    //Get by Id
    public ProductResponseDTO getById(Long id){
        return restClient.get()
                .uri("/api/product/{id}",id)
                .retrieve()
                .body(ProductResponseDTO.class);
    }

    //Create
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO){
        return restClient.post()
                .uri("/api/product")
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestDTO)
                .retrieve()
                .body(ProductResponseDTO.class);
    }

    //update
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO ){
        return restClient.put()
                .uri("/api/product/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestDTO)
                .retrieve()
                .body(ProductResponseDTO.class);
    }

    public void  deleteProduct(Long id){
             restClient.delete()
                .uri("/api/product/{id}",id)
                .retrieve()
                .toBodilessEntity();
    }

}
