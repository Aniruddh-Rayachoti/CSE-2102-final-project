package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RequestBody;  


@RestController 
public class MyRestController {

  @GetMapping(path="/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
      return "Good day!";
  }

  //  curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/say-hi-back?data=Hi_there
  @PostMapping(path="/say-hi-back", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy␣your␣day!\n") String data) {
    return "Echo: " + data;
  }
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@ias.edu"
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@iasedu"
  @PostMapping(path="/email-address-valid", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    if (email.contains("@") && email.contains(".")) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }   
    return "Email check: " + email + " is " + data + "\n";
  }

  @PostMapping(path="/password-quality", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String PasswordQuality(@RequestParam(value = "password") String password) {
    String data = "";
    if (password.length() >=8) {
      if (password.chars().anyMatch(Character::isUpperCase) && password.chars().anyMatch(Character::isLowerCase) && password.chars().anyMatch(Character::isDigit) && password.chars().anyMatch(ch -> "!@#$%^&*()".indexOf(ch) != -1)) {
        data = "Strong Password.";
      } else {
        data = "Weak Password.";
      }
    } else {
      data = "Weak Password.";
    }   
    return "Password check: " + password + " is " + data + "\n";
  }
}