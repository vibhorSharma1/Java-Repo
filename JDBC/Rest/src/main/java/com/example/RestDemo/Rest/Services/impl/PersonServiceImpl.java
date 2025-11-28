package com.example.RestDemo.Rest.Services.impl;

import com.example.RestDemo.Rest.Services.PersonServices;
import com.example.RestDemo.Rest.dto.Person;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class PersonServiceImpl implements PersonServices {
    Person amit=new Person("Amit","Goa",23,"M","B.tech");
    Person sumit=new Person("Sumit","Goa",23,"M","B.tech");
    Person neha=new Person("Neha","Goa",23,"F","B.tech");
    Person angle_priya=new Person("Angle Priya","Goa",23,"F","B.tech");
    Person ayushi=new Person("Ayushi","Goa",23,"F","B.tech");
    List<Person> personList=new ArrayList<>();
    @Value("${user.gender}")
    String usergender;
    @Override
    public List<Person> getAllPersonData() {
     personList.add(amit);
     personList.add(sumit);
     personList.add(neha);
     personList.add(angle_priya);
     personList.add(ayushi);
     return personList;
    }

    @Override
    public List<Person> filteredPersonData(List<Person> personList) {
        List<Person> filterData=new ArrayList<>();
        for(Person pr:personList){
            if(usergender.equalsIgnoreCase(pr.getGender())){
                filterData.add(pr);
            }
        }
        return filterData;
    }
}
