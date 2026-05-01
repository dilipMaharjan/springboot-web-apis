package com.dmed.webapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api")
public class HelloWebApiController {
    @GetMapping("/hello-webapi") 
    public ResponseEntity<String> helloWebApis(){
        return new ResponseEntity<>("Hello, Springboot Webapi!", HttpStatus.OK);
    }
}
