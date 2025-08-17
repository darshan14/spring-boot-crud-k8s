package com.javatechie.crud.example.controller;

import com.javatechie.crud.example.entity.Product;
import com.javatechie.crud.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/view/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // Show all products
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", service.getProducts());
        return "products";  // maps to products.html
    }

    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product"; // maps to add-product.html
    }

    // Handle add
    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        service.saveProduct(product);
        return "redirect:/view/products";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Product product = service.getProductById(id);
        model.addAttribute("product", product);
        return "edit-product"; // maps to edit-product.html
    }

    // Handle update
    @PostMapping("/update")
    public String updateProduct(@ModelAttribute Product product) {
        service.updateProduct(product);
        return "redirect:/view/products";
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "redirect:/view/products";
    }
}
