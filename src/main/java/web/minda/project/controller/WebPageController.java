package web.minda.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/portfolio")
public class WebPageController {
	
	@RequestMapping("/deepak-portfolio")
	public String forwardToReact() {
		System.out.println("running");
		return "forward:/deepak-portfolio/index.html";
	}
	
}
