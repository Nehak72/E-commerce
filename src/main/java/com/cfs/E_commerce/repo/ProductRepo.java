package com.cfs.E_commerce.repo;

import com.cfs.E_commerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository <Product,Long>
{


}
