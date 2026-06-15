package com.example.task02.vo.requestVO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestVO {


    private String name;
    private BigDecimal price;
    private int qty;


}
