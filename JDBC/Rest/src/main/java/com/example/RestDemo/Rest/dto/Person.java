package com.example.RestDemo.Rest.dto;

public class Person {
    private  String name;
    private String city;
    private  int age;
    private String gender;
    private String education;

    public String getName() {
        return name;
    }

    public Person(String name, String city, int age, String gender, String education) {
        this.name = name;
        this.city = city;
        this.age = age;
        this.gender = gender;
        this.education = education;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", education='" + education + '\'' +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEducation() {
        return education;
    }
}
