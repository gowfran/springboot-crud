package com.fran.curso.springboot.app.springbootcrud.services;

import com.fran.curso.springboot.app.springbootcrud.entities.Product;
import com.fran.curso.springboot.app.springbootcrud.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
        return (List<Product>) productRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    /**
     * Deletes a product from the database if it exists.
     * @param product
     * @return
     */
    @Transactional
    @Override
    public Optional<Product> delete(Product product) {
        Optional<Product> optionalProduct = productRepository.findById(product.getId());
        optionalProduct.ifPresent(productDb -> {
            productRepository.delete(productDb);
        });
        return optionalProduct;
    }
}
