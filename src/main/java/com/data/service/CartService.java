package com.data.service;

import com.data.entity.Account;
import com.data.entity.Cart;
import com.data.entity.Product;
import com.data.repository.CartRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CartService {

    CartRepository cartRepository;

    public List<Cart> getCartByAccount(Account account) {
        return cartRepository.findByAccount(account);
    }

    public Cart addToCart(Account account, Product product, int quantity) {
        List<Cart> items = cartRepository.findByAccount(account);
        for (Cart item : items) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + quantity);
                return cartRepository.save(item);
            }
        }
        Cart cart = new Cart();
        cart.setAccount(account);
        cart.setProduct(product);
        cart.setQuantity(quantity);
        cart.setPrice(product.getPrice());
        return cartRepository.save(cart);
    }

    public void removeFromCart(Account account, int productId) {
        cartRepository.deleteByAccountAndProduct_Id(account, productId);
    }

    public void clearCart(Account account) {
        List<Cart> carts = cartRepository.findByAccount(account);
        cartRepository.deleteAll(carts);
    }

    public double getTotalPrice(Account account) {
        return cartRepository.findByAccount(account).stream()
                .mapToDouble(c -> c.getPrice() * c.getQuantity())
                .sum();
    }
}


