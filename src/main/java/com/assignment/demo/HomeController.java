package com.assignment.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        System.out.println("AWD Demo API Called");
        return "Abhishek Bansal AWS Demo Java App Running";
    }
}
