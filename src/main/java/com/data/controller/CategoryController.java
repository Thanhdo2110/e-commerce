package com.data.controller;

import com.data.entity.Category;
import com.data.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryController {

    CategoryService categoryService;

    @GetMapping("")
    public String list(Model model) {
        List<Category> categories = categoryService.getAllCategory();
        model.addAttribute("categories", categories);
        return "category/CategoryList";
    }

    @GetMapping("/add")
    public String add() {
        return "category/CategoryAdd";
    }

    @PostMapping("/save")
    public String save(@RequestParam String categoryName) {
        Category category = new Category();
        category.setCategoryName(categoryName);
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Optional<Category> opCategory = categoryService.findById(id);
        if (opCategory.isEmpty()) {
            return "redirect:/categories";
        }
        model.addAttribute("category", opCategory.get());
        return "category/CategoryEdit";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable int id,
                         @RequestParam String categoryName) {
        Optional<Category> opCategory = categoryService.findById(id);
        if (opCategory.isPresent()) {
            Category category = opCategory.get();
            category.setCategoryName(categoryName);
            categoryService.saveCategory(category);
        }
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        Optional<Category> opCategory = categoryService.findById(id);
        if (opCategory.isPresent()) {
            categoryService.deleteCategory(id);
        }
        return "redirect:/categories";
    }
}