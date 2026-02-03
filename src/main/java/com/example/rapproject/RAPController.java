package com.example.rapproject;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RAPController {
	
	@GetMapping("/")
	public String index() {
		return "redirect:/rap";
	}
}	
