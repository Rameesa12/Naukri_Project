package page_pkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	

	 WebDriver driver;
	 WebDriverWait wait;

	 @FindBy(xpath = "//div[text()='Jobs']")
	 WebElement naukridrop;
	 
	 @FindBy(xpath = "//*[@id='root']")
	 WebElement Screenshothp;

	    
	    
	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver,this);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    }

	    public String Naukrititleverifn() {
	    	return driver.getTitle();
	    }
	    
	    public void dropnaukri() {
	    	wait.until(ExpectedConditions.visibilityOf(naukridrop));
	        wait.until(ExpectedConditions.elementToBeClickable(naukridrop));
	    	
	    	Actions act = new Actions(driver);
	        act.moveToElement(naukridrop).perform();
	    	naukridrop.click();
	    }
	    
	    public void screenshot() throws IOException, InterruptedException {
	    	Thread.sleep(8000); // wait for checkout page to fully load
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileHandler.copy(src, new File("./screenshots1/screenshotHp.png"));
	        System.out.println("Checkout page screenshot saved successfully");
	    	
	    }
	    
	
}
	
	


