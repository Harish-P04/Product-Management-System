package com.example.pms.controller;

import com.example.pms.model.Product;
import com.example.pms.service.ProductService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    private boolean check(HttpSession s){
        return s.getAttribute("user") == null;
    }

    @GetMapping
    public List<Product> getAll(HttpSession s){
        if(check(s)) throw new RuntimeException("Unauthorized");
        return service.getAll();
    }

    @PostMapping
    public Product add(@RequestBody Product p, HttpSession s){
        if(check(s)) throw new RuntimeException("Unauthorized");
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p, HttpSession s){
        if(check(s)) throw new RuntimeException("Unauthorized");
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, HttpSession s){
        if(check(s)) throw new RuntimeException("Unauthorized");
        service.delete(id);
    }
}