package com.fileStructure.login.BLLogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fileStructure.login.DLLogin.Usrname;


@Service
public class Login {
	
	@Autowired
	Usrname name;
	
	public boolean getUsername(String username, String password) {
		if(username == "admin" && password == "pass" 
				&& name.Username(username) == "admin") {
			return true;
		} else {
			return false;
		}
	}

}
