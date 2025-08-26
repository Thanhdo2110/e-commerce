package com.data.repository;

import com.data.entity.Account;
import com.data.entity.Cart;
import com.data.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {

    List<Cart> findByAccount(Account account);

    void deleteByAccountAndProduct_Id(Account account, int productId);

    Cart findByAccountAndProduct(Account account, Product product);
}