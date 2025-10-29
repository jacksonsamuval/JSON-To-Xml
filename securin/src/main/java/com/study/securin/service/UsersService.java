package com.study.securin.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.study.securin.model.Products;
import com.study.securin.model.Users;
import com.study.securin.repo.ProductRepo;
import com.study.securin.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class UsersService {
    @Autowired
    private UsersRepo usersRepo;
    @Autowired
    private ProductRepo productRepo;

    public void importUsersFromJson(){
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/users.json");
            List<Users> usersList = mapper.readValue(inputStream, new TypeReference<List<Users>>() {});
            usersRepo.saveAll(usersList);
            System.out.println("Saved Successfully");
        } catch (Exception e){
            System.out.println("Failed To Add Data");
        }
    }

    public void saveProducts(){
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/products.json");
            List<Products> products = mapper.readValue(inputStream, new TypeReference<List<Products>>() {});
            productRepo.saveAll(products);
            System.out.println("Saved products");
        } catch (Exception e){
            System.out.println("Error adding Products");
        }
    }

    public ResponseEntity<?> getMinAndMax(Long min, Long max) {
        try {
            List<Products> products = productRepo.findByPriceBetween(min,max);
            return ResponseEntity.status(200).body(products);
        } catch (Exception e){
            return ResponseEntity.status(400).body("error");
        }
    }

    public ResponseEntity<?> findMax() {
        try {
            List<Products> products = productRepo.findFirstByOrderByPriceDesc();
            return ResponseEntity.status(200).body(products);
        } catch (Exception e){
            return ResponseEntity.status(400).body("error");
        }
    }

    public ResponseEntity<?> findMin() {
        try {
            List<Products> products = productRepo.findMinByPrice();
            return ResponseEntity.status(200).body(products);
        } catch (Exception e){
            return ResponseEntity.status(400).body("error");
        }
    }

    public ResponseEntity<?> saerch(String value) {
        try {
            List<Products> products = productRepo.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrBrandContainingIgnoreCase(value,value,value);
            return ResponseEntity.status(200).body(products);
        } catch (Exception e){
            return ResponseEntity.status(400).body("error");
        }
    }

    public ResponseEntity<?> filter(String name, String category, String brand) {
        try {
            List<Products> products = productRepo.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndBrandContainingIgnoreCase(name,category,brand);
            return ResponseEntity.status(200).body(products);
        } catch (Exception e){
            return ResponseEntity.status(400).body("error");
        }
    }
}
