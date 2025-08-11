package com.fileStructure.login.ControllerLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.fileStructure.login.BLLogin.BLSamples;

@RestController
public class SamplesController {
	
	@Autowired
	BLSamples blSamples;

}
