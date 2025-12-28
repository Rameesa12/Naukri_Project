package test_pkg;

import org.testng.annotations.Test;
import base_pkg.BaseClass1;
import page_pkg.DOB_page;

public class Dob_test extends BaseClass1 {

    @Test(priority = 1)
    public void updateDOBTest() {
        DOB_page dobPage = new DOB_page(driver);

        String day = "8";
        String month = "Sep";
        String year = "2000";

        dobPage.updateDOB(day, month, year);
    }
}
