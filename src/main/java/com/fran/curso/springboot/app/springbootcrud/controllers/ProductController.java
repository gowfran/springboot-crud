package com.fran.curso.springboot.app.springbootcrud.controllers;

import com.fran.curso.springboot.app.springbootcrud.entities.Product;
import com.fran.curso.springboot.app.springbootcrud.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products") // maps HTTP requests to /api/products to this controller
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping // maps HTTP GET requests to the list() method
    public List<Product> list(){
        return productService.findAll();
    }

    @GetMapping("/{id}") // maps HTTP GET requests to /api/products/{id} to the view() method
    public ResponseEntity<?> view(@PathVariable Long id){
        Optional<Product> optionalProduct = productService.findById(id);
        if (optionalProduct.isPresent()) {
            return ResponseEntity.ok(optionalProduct.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping // maps HTTP POST requests to the create() method
    public ResponseEntity<Product> create(@RequestBody Product product){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
    }

    @PutMapping("/{id}") // maps HTTP PUT requests to /api/products/{id} to the update() method
    public ResponseEntity<Product> update(@RequestBody Product product, @PathVariable Long id){
        Optional<Product> optionalProduct = productService.update(id, product);
        if(optionalProduct.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(optionalProduct.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}") // maps HTTP DELETE requests to /api/products/{id} to the delete() method
    public ResponseEntity<?> delete(@PathVariable Long id){
    Optional<Product> optionalProduct = productService.delete(id);
    if (optionalProduct.isPresent()) {
        return ResponseEntity.ok(optionalProduct.orElseThrow());
    }
    return ResponseEntity.notFound().build();
    }
}
