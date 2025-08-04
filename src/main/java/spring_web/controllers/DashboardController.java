package spring_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class DashboardController {
	
	@GetMapping("/dash")
	public String getDashBoard(Model model) {
		model.addAttribute("message","Hello from spring + Thymleaf!");
		return "home";
	}

}
