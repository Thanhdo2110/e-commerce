package com.data.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "product_name" , unique = true , nullable = false,
    columnDefinition = "varchar(100)")
    String productName;

    @Column(name= "description" , unique = true,nullable = false,
    columnDefinition = "varchar(255)")
    String description;

    @Column(name="price" , unique = true ,nullable = false)
    double price;

    @Column(name="stock",unique = true,nullable = false)
    int stock;

    @ManyToOne
    @JoinColumn(name = "category_id")
    Category category;
}
