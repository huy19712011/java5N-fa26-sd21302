package com.example.java5nfa26sd21302.controller;

import com.example.java5nfa26sd21302.entity.Product;
import com.example.java5nfa26sd21302.service.CategoryService;
import com.example.java5nfa26sd21302.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/products")
    public String listProducts(Model model) {

/*        // get data from DB
        List<Product> products = productService.getAllProducts();

        // send data to view
        model.addAttribute("products", products);

        return "views/products";*/

        return findPaginated(1, "name", "asc", model);
    }

    @GetMapping("/products/page/{pageNo}")
    private String findPaginated(@PathVariable int pageNo,
                                 @RequestParam("sortField") String sortField,
                                 @RequestParam("sortDir") String sortDir,
                                 Model model) {

        int pageSide = 1;

        Page<Product> page = productService.findPaginated(pageNo, pageSide, sortField, sortDir);
        List<Product> products = page.getContent();

        // send data to view
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());

        model.addAttribute("pageSide", pageSide);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("products", products);

        return "views/products";
    }

    @GetMapping("/products/showNewProductForm")
    public String showNewProductForm(Model model) {

        Product product = new Product();
        model.addAttribute("product", product);

        model.addAttribute("categories", categoryService.getAllCategories());

        return "views/new_product";
    }

    @PostMapping("products/saveProduct")
    public String saveProduct(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "views/new_product";
        }

        productService.saveProduct(product);

        return "redirect:/products";
    }
}
