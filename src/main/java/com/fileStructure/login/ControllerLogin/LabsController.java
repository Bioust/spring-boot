package com.fileStructure.login.ControllerLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.fileStructure.login.BLLogin.BLLabs;

@RestController
public class LabsController {
	
	@Autowired
	BLLabs blLabs;

}
