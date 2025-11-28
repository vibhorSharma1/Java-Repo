package com.example.RestDemo.Rest.Services;

import com.example.RestDemo.Rest.dto.Person;

import java.util.List;

public interface PersonServices {
    List<Person> getAllPersonData();
    List<Person>  filteredPersonData(List<Person> personList);
}
