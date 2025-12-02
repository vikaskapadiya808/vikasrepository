package com.hinchkley.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Viewcontroller {

	@GetMapping("/index.htm")
	public String index() {
		
		return "index";
	}
	
}
