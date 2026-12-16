package com.kirtan.clsb;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@GetMapping("/first")
	public List<String> retList(){
		List<String> la = new ArrayList<String>();
		for(int i = 0; i < 101; i++) {
			la.add("Sqrt = "+Math.sqrt(i));
		}
		return la;
	}
	
	@PostMapping("/sec")
	public String retStra() {
		return "Post method service return";
	}
}
