package com.fran.curso.springboot.app.springbootcrud.controllers;

import com.fran.curso.springboot.app.springbootcrud.ProductValidation;
import com.fran.curso.springboot.app.springbootcrud.entities.Product;
import com.fran.curso.springboot.app.springbootcrud.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/products") // maps HTTP requests to /api/products to this controller
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private ProductValidation productValidation;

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
    public ResponseEntity<?> create(@Valid @RequestBody Product product, BindingResult result){
        productValidation.validate(product, result);
        if(result.hasFieldErrors()){
            return validation(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
    }

    @PutMapping("/{id}") // maps HTTP PUT requests to /api/products/{id} to the update() method
    public ResponseEntity<?> update(@Valid @RequestBody Product product, BindingResult result, @PathVariable Long id){ // BindingResult is used to check for validation errors and must be placed immediately after the @Valid parameter
        productValidation.validate(product, result);
        if(result.hasFieldErrors()){
            return validation(result);
        }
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

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(),"El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
