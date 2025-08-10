package com.data.controller;

import com.data.service.CategoryService;
import com.data.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import javax.swing.text.html.parser.Entity;

@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class HomeController {
    @Autowired
    ProductService productService;

    @Autowired
    CategoryService categoryService;

    @GetMapping("/")
    public String home(Model model, @RequestParam(required = false) Integer categoryId, @RequestParam(required = false) String keyword) {
        model.addAttribute("categories", categoryService.getAllCategory());
        if (keyword != null) {
            model.addAttribute("products", productService.searchProduct(keyword));
        }else if (categoryId != null) {
            model.addAttribute("products", productService.getProductByCategory(categoryId));
        } else {
            model.addAttribute("products", productService.getAllProduct());
        }
        return "index";
    }
    @GetMapping("/products/{id}")
    public String productDetail(Model model , @PathVariable int id){
        return productService.getProductById(id).map(product -> {
            model.addAttribute("product" ,product);
                    return "product-detail";
        })
                .orElse("redirect:/");
    }
}
