package com.data.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Table(name = "categorys")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "category_name" , unique = true , nullable = false,
    columnDefinition = "varchar(100)")
    String categoryName;

    @OneToMany (mappedBy = "category")
    List<Product> products;
}
