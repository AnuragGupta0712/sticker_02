//package com.eazybytes.eazystore.entity;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import org.hibernate.annotations.ColumnDefault;
//
//import java.math.BigDecimal;
//import java.time.Instant;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "PRODUCTS")
//public class Product {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "PRODUCT_ID", nullable = false)
//    private Long id;
//
//    @Column(name = "NAME", nullable = false, length = 250)
//    private String name;
//
//    @Column(name = "DESCRIPTION", nullable = false, length = 500)
//    private String description;
//
//    @Column(name = "PRICE", nullable = false, precision = 10, scale = 2)
//    private BigDecimal price;
//
//    @Column(name = "POPULARITY", nullable = false)
//    private Integer popularity;
//
//    @Column(name = "IMAGE_URL", length = 500)
//    private String imageUrl;
//
//    @ColumnDefault("CURRENT_TIMESTAMP")
//    @Column(name = "CREATED_AT", nullable = false)
//    private Instant createdAt;
//
//    @Column(name = "CREATED_BY", nullable = false, length = 20)
//    private String createdBy;
//
//    @ColumnDefault("NULL")
//    @Column(name = "UPDATED_AT")
//    private Instant updatedAt;
//
//    @ColumnDefault("NULL")
//    @Column(name = "UPDATED_BY", length = 20)
//    private String updatedBy;
//
//}

// ABOVE WAS THE ORIGINAL CODE I WAS USING , THE BELOW IS THE CORRECTED VERSION MADE USING CHAT GPT
package com.eazybytes.eazystore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false, length = 250)
    private String name;

    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "popularity", nullable = false)
    private Integer popularity;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "created_by", nullable = false, length = 20)
    private String createdBy;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    @Column(name = "updated_by", length = 20)
    private String updatedBy;
}
