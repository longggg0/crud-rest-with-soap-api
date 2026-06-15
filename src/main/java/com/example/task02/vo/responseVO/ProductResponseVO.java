package com.example.task02.vo.responseVO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseVO {

    private Long id ;
    private String name;
    private BigDecimal price;
    private int qty;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
