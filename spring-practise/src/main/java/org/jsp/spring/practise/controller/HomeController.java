package org.jsp.spring.practise.controller;

import org.jsp.spring.practise.dto.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/User")
public class HomeController 
{
	@PostMapping(value = "/print")
	public String printUser(@RequestBody User u) 
	{
		System.out.println("User Id: "+u.getId());
		System.out.println("User Name: "+u.getName());
		System.out.println(("phone Number: "+u.getPhone()));
		System.out.println("Email Id: "+u.getEmail());
		System.out.println("password: "+u.getPassword());
		return "printed the user details";
	}
}