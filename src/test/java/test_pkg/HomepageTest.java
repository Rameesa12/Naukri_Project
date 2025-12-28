package test_pkg;

import java.io.IOException;

import org.testng.annotations.Test;

import base_pkg.BaseClass1;

public class HomepageTest extends BaseClass1{
	

	@Test(priority=1, dependsOnMethods = "loginValidation")
    public void Naukri() {
		String expcttitle = "Jobs - Recruitment - Job Search - Employment - Job Vacancies - Naukri.com";

        String actualtitle = homeobj.Naukrititleverifn();
        
        if (expcttitle.equals(actualtitle)) {
            System.out.println("title correct");
        } else {
            System.out.println("title not correct");
        }

    }
    
    @Test(priority=2)
    public void naukridropdown() {
        homeobj.dropnaukri();  
    }
    
    @Test(priority=3)
    public void Screenshots() throws IOException, InterruptedException {
    	homeobj.screenshot();
    	System.out.println("screenshot taken successfully");
    }
    
    

}
