package com.m15.calci;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControllerCalci {
	@GetMapping("/")
	public String loadCalci() {
	return "calci.html";
	}
	 @GetMapping("/add")
	   public String add(@RequestParam("num1") int num1 ,@RequestParam("num2") int num2,ModelMap map) {
		   map.put("num1",num1);
		   map.put("num2", num2);
		   map.put("result", num1+num2);
		   return "calci.html";
	   }
	   @GetMapping("/sub")
	   public String sub(@RequestParam("num1") int num1 ,@RequestParam("num2") int num2,ModelMap map) {
		   map.put("num1",num1);
		   map.put("num2", num2);
		   map.put("result", num1-num2);
		   return "calci.html";
	   }
	   @GetMapping("/mul")
	   public String mul(@RequestParam("num1") int num1 ,@RequestParam("num2") int num2,ModelMap map) {
		   map.put("num1",num1);
		   map.put("num2", num2);
		   map.put("result", num1*num2);
		   return "calci.html";
	   }
	   @GetMapping("/div")
	   public String div(@RequestParam("num1") double num1 ,@RequestParam("num2") double num2,ModelMap map) {
		   map.put("num1",num1);
		   map.put("num2", num2);
		   map.put("result", num1/num2);
		   return "calci.html";
	   }
	   @GetMapping("/mod")
	   public String mod(@RequestParam("num1") double num1 ,@RequestParam("num2") double num2,ModelMap map) {
		   map.put("num1",num1);
		   map.put("num2", num2);
		   map.put("result", num1%num2);
		   return "calci.html";
	   }

}
