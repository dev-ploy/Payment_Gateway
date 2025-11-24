package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Controller
@RequestMapping("/payments")
@CrossOrigin("*")
public class WebController {
    @GetMapping("/")
    public String index(){
        return "payment";
    }
//    @GetMapping("/success")
//    public String success(){
//        return "payment successful";
//    }
    @GetMapping("/cancel")
    public String cancel(){
        return "payment canceled";
    }

}
