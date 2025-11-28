package com.example.RestDemo.Rest.controller;

import com.example.RestDemo.Rest.Services.PersonServices;
import com.example.RestDemo.Rest.Services.impl.PersonServiceImpl;
import com.example.RestDemo.Rest.dto.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api")
public class TinderController {
    @Autowired
    PersonServices person;
    @GetMapping("/getpersons")
    List<Person> getAllPersons(){
       List<Person> allpersons=   person.getAllPersonData();
       List<Person> filter=person.filteredPersonData(allpersons);
       return filter;
    }
}
