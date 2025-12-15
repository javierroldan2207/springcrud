package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PersonController {
	
	@GetMapping("/")
	public String showPerson(Model model) {
		
		return "person";
	}
	
	
}
