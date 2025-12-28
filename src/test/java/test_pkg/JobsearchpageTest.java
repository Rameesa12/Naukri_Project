package test_pkg;

import org.testng.annotations.Test;
import base_pkg.BaseClass1;

public class JobsearchpageTest extends BaseClass1 {

    @Test(priority = 3)
    public void jobSearchTest() throws InterruptedException  {
    	
        jobobj.searchJob("Software Testing","Fresher (less than 1 year)","Kerala");
        System.out.println("Job search completed");
        
    }
}
