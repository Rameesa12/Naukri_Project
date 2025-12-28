package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.DOB_page;
import page_pkg.HomePage;
import page_pkg.JobsearchPage;
import page_pkg.NaukiriLogin;
import page_pkg.ResUpldPage;

public class BaseClass1 {
	
	public static WebDriver driver;
	public JobsearchPage jobobj;
	public NaukiriLogin obj;	
	public HomePage homeobj;
	public ResUpldPage resumeobj;
	public DOB_page dobobj;
	
	@BeforeTest
	public void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void objmthd() throws InterruptedException {
		jobobj = new JobsearchPage(driver);
		obj = new NaukiriLogin(driver);	
		homeobj = new HomePage(driver);
		resumeobj = new ResUpldPage(driver);
		dobobj = new DOB_page(driver);
		
		Thread.sleep(2000);
	}	
	
	 @AfterTest
	 public void tearDown() {
		 if (driver !=null) {
			 driver.quit();
		 }
	 }
	 

}
