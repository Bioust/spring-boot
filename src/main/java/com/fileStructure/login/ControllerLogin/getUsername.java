package com.fileStructure.login.ControllerLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fileStructure.login.BLLogin.Login;

@RestController
public class getUsername {
	
	@Autowired
	Login login;
	
	@GetMapping("/login")
	public boolean usrname() {
		return login.getUsername("admin", "pass");
	}

}
