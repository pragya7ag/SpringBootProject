package com.onlyjavatech.pragya;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class TestContoller {
	
	@RequestMapping("/test")
	
	public String firstHandler() {
		return "Just for testing !! ";
	}
}
