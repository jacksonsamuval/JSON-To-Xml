package com.study.securin.repo;

import com.study.securin.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Products,Integer> {
    List<Products> findByPriceBetween(Long min, Long max);

    @Query(value = "SELECT * FROM products where price = (SELECT MAX(price) from products)",nativeQuery = true)
    List<Products> findMaxByPrice();

    @Query(value = "SELECT * FROM products where price = (SELECT MIN(price) FROM products)", nativeQuery = true)
    List<Products> findMinByPrice();
    List<Products> findFirstByOrderByPriceDesc();
    List<Products> findFirstByOrderByPriceAsc();
    List<Products> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrBrandContainingIgnoreCase(String value, String value1, String value2);
    List<Products> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndBrandContainingIgnoreCase(String value, String value1, String value2);
}
