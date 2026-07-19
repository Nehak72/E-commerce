package com.cfs.E_commerce.service;

import com.cfs.E_commerce.model.Product;
import com.cfs.E_commerce.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getAllProducts()
    {
        return productRepo.findAll();

    }

    public Product getProductById(Long id)
    {
        return productRepo.findById(id).orElse(null);
    }

    public Product addProduct(Product product)
    {
        return productRepo.save(product);
    }

    public void deleteProduct(Long id){
        productRepo.deleteById(id);
    }
}
