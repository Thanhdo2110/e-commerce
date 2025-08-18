package com.data.controller;

import com.data.entity.Product;
import com.data.service.CategoryService;
import com.data.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class HomeeController {
    ProductService productService;

    CategoryService categoryService;

    @GetMapping("i")
    public String home(Model model, @RequestParam(required = false) Integer categoryId, @RequestParam(required = false) String keyword) {
        model.addAttribute("categories", categoryService.getAllCategory());
        if (keyword != null) {
            model.addAttribute("products", productService.searchProduct(keyword));
        }else if (categoryId != null) {
            model.addAttribute("products", productService.getProductByCategory(categoryId));
        } else {
            model.addAttribute("products", productService.getAllProduct());
        }
        return "indexx";
    }
}
