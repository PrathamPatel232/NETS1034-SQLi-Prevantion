package com.pp.assignment1.model;

/**
 * @author - each team member who wrote this has to write this..
 * @date -
 * Description - This is model class for student.. has all registration fields
 */

public class Student {

    private String userId;
    private String password;
    private String name;
    private String address;
    private String country;
    private String zipCode;
    private String email;
    private String sex;
    private String language;
    private String about;
   
    // Getters
    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getCountry() {
        return country;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getEmail() {
        return email;
    }

    public String getSex() {
        return sex;
    }

    public String getLanguage() {
        return language;
    }

    public String getAbout() {
        return about;
    }

    // Setters
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setAbout(String about) {
        this.about = about;
    }


}