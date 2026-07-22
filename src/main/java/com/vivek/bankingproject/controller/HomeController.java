package com.vivek.bankingproject.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    //creating the http request get
    @GetMapping("/")
    public String Home(){
        return "hi am vivek reddy";
    }


}
