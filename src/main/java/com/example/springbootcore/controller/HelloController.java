package com.example.springbootcore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootcore.bean.Pig;



@RestController

public class HelloController {
	@Autowired
	private Pig pig;
//	@RequestMapping(method = RequestMethod.GET,value = {"/haha","/hello"})
    @GetMapping(value = {"/haha","/hello"})
    public String hello(){
    	
        return pig.toString();
    }

}
