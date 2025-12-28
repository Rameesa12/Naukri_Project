package test_pkg;

import org.testng.annotations.Test;
import base_pkg.BaseClass1;

public class UpldTest extends BaseClass1 {

    @Test(priority = 3)
    public void uploadResumeTest() {
    	
        String filePath = "C:\\Users\\ramee\\OneDrive\\Desktop\\New Resume.pdf"; 
        resumeobj.UploadResume(filePath);
    }
    
    
}
