package com.fileStructure.login.ControllerLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fileStructure.login.BLLogin.ServiceLogin;


@RestController
public class ControllergetUsername {
	
	@Autowired
	ServiceLogin login;
	
	@GetMapping("/login")
	public String usrname() {
		
	    if (login.getUsername("admin", "pass")) 
	        return "Login successful";
	     else 
	        return "Invalid credentials";
	}

}
