package com.study.securin.controller;

import com.study.securin.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {
    @Autowired
    private UsersService usersService;
    @GetMapping("/get-min-max")
    public ResponseEntity<?> getMinAndMax(@RequestParam Long min, @RequestParam Long max){
        return usersService.getMinAndMax(min,max);
    }

    @GetMapping("/get-max")
    public ResponseEntity<?> getMax(){
        return usersService.findMax();
    }

    @GetMapping("/get-min")
    public ResponseEntity<?> getMin(){
        return usersService.findMin();
    }

    @GetMapping("/search/{value}")
    public ResponseEntity<?> search(@PathVariable String value){
        return usersService.saerch(value);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> filter(@RequestParam(required = false, defaultValue = "")String name,
                                    @RequestParam(required = false, defaultValue = "")String category,
                                    @RequestParam(required = false, defaultValue = "")String brand){
        return usersService.filter(name,category,brand);
    }
}
