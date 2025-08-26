package com.data.controller;

import com.data.entity.Account;
import com.data.entity.Product;
import com.data.service.AccountService;
import com.data.service.CartService;
import com.data.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CartController {

    CartService cartService;
    AccountService accountService;
    ProductService productService;

    @GetMapping("/{accountId}")
    public String viewCart(@PathVariable int accountId, Model model) {
        Account account = accountService.findById(accountId).orElseThrow();
        model.addAttribute("cartItems", cartService.getCartByAccount(account));
        model.addAttribute("totalPrice", cartService.getTotalPrice(account));
        return "cart/CartList";
    }
    @PostMapping("/add")
    public String addToCart(@RequestParam int accountId,
                            @RequestParam int productId,
                            @RequestParam(defaultValue = "1") int quantity) {
        Account account = accountService.findById(accountId).orElseThrow();
        Product product = productService.getProductById(productId).orElseThrow();
        cartService.addToCart(account, product, quantity);
        return "redirect:/cart/" + accountId;
    }

    @GetMapping("/remove/{accountId}/{productId}")
    public String removeFromCart(@PathVariable int accountId,
                                 @PathVariable int productId) {
        Account account = accountService.findById(accountId).orElseThrow();
        cartService.removeFromCart(account, productId);
        return "redirect:/cart/" + accountId;
    }

    @GetMapping("/clear/{accountId}")
    public String clearCart(@PathVariable int accountId) {
        Account account = accountService.findById(accountId).orElseThrow();
        cartService.clearCart(account);
        return "redirect:/cart/" + accountId;
    }
}

