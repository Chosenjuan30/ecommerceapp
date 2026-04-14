
package com.dreamcommerce.controller;

import com.dreamcommerce.entity.Product;
import com.dreamcommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

 private final ProductRepository repo;

 @PostMapping
 public Product create(@RequestBody Product p){
  return repo.save(p);
 }

 @GetMapping
 public List<Product> all(){
  return repo.findAll();
 }
}
