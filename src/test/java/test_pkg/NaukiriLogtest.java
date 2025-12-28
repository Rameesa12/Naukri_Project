package test_pkg;

import org.testng.annotations.Test;

import base_pkg.BaseClass1;
//import page_pkg.SwagLogin;

public class NaukiriLogtest extends BaseClass1 {
	
		
	@Test (priority = 1)
	public void loginValidation() {
		obj.login("rameesamtp0@gmail.com","Ramee@123");

	}
	
	@Test (priority = 2)
	public void logincheck() {
		
		@SuppressWarnings("unused")
		String expurl = "https://www.naukri.com/";	//login page url 
		String acturl = obj.urlValidation();
		
		if (acturl.contains("naukri.com")) {
		    System.out.println("Login successful");
		} else {
		    System.out.println("login failed");
		}

	}
	
}
