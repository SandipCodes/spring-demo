package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pojo.AdditionRequest;
import com.example.demo.pojo.UserDetails;

import lombok.extern.slf4j.Slf4j;

//@Controller 
//@ResponseBody

@RestController
@RequestMapping("/demo")
public class DemoController {

	@GetMapping("/hello")
	public String HelloWorld() {
		
	  
		return "Welcome to Spring" ;
	}
	
	@PostMapping(value= "/add/{path1}" ,consumes = "application/x-www-form-urlencoded" )
	public String  add(@RequestParam int num1,
			           @RequestParam int num2,
			           @PathVariable String path1,
			           @RequestHeader String header,
		//	           @RequestBody String requestBody,
			           @RequestBody UserDetails userDetails,
			           @ModelAttribute AdditionRequest request) {
			//return "Values are "+ num1 + " and  "+ num2;
		int res=num1+num2;
//		return "Addition is : "+res+" \n Header is: " +header+ "\n requestBody is: " + requestBody + "\n userDetails: "+ userDetails;
		return "Addition is : "+res+" \n Header is: " +header + "\n userDetails: "+ userDetails + "\n AdditionReq: "+ request;

	}
	
	@PostMapping(value="/testdata" ,consumes = "application/x-www-form-urlencoded")
	public int test(@ModelAttribute AdditionRequest request) {
	
		return request.getNum1()+request.getNum2();
	}
	
	@GetMapping("/index")
	public String indexFile() {
		return "/index.html";
	}
}