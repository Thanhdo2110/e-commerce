package com.data.service;

import com.data.entity.Product;
import com.data.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CartService {
    Map<Integer, Integer> cart = new HashMap<>();

    @Autowired
    ProductRepository productRepository;

    public CartService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addToCart(int productId){
        if(cart.containsKey(productId)){
            cart.put(productId,cart.get(productId)+1);
        }else{
            cart.put(productId,1);
        }
    }

    public void removeFromCart(int productId){
        cart.remove(productId);
    }

    public Map<Product,Integer> getCartItem() {
        Map<Product, Integer> items = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product product = productRepository.findById(entry.getKey()).orElse(null);
            if (product != null){
                items.put(product , entry.getValue());
            }
        }
        return items;
    }

    public double getTotalPrice(){
        double total = 0;
        for(Map.Entry<Product, Integer> entry : getCartItem().entrySet()){
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void clearCart(){
        cart.clear();
    }
}
