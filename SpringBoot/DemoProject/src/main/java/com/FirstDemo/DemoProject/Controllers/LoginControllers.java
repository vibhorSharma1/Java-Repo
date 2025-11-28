package com.FirstDemo.DemoProject.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginControllers {
    @GetMapping("/")
    public Map<String, String> login(){
        Map<String, String> map = new HashMap<>();
        map.put("name","vibhor");
        map.put("age","21");

        return map;
    }
}
