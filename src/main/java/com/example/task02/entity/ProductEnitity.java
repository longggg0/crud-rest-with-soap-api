package com.example.task02.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "products")
public class ProductEnitity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price ;

    @Column(nullable = false)
    private int qty;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist()
    public void beforeCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate()
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }


}
