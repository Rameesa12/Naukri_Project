package page_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobsearchPage {

    WebDriver driver;
    WebDriverWait wait;
    
//    @FindBy(xpath = "//div[text()='Jobs']")
//    WebElement jobsMenu;
    
    //new copy paste 
    
    @FindBy(xpath = "//span[@class='nI-gNb-sb__placeholder' and text()='Search jobs here']")
    WebElement searchMenu;

    @FindBy(xpath = "//input[@placeholder='Enter keyword / designation / companies']")
    WebElement keywordField;

    @FindBy(xpath = "//span[text()='Select experience']")
    WebElement experienceDropdown;

    @FindBy(xpath = "//input[@placeholder='Enter location']")
    WebElement locationField;

    @FindBy(xpath = "//button[contains(@class,'search-btn')]")
    WebElement searchBtn;

    public JobsearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void searchJob(String designation,String exp,String location) throws InterruptedException {
    	
    	wait.until(ExpectedConditions.visibilityOf(searchMenu));
        wait.until(ExpectedConditions.elementToBeClickable(searchMenu)).click();
    	
//        Actions act = new Actions(driver);
//        act.moveToElement(jobsMenu).perform();
//        jobsMenu.click();
//        
        //new 
        
        
        wait.until(ExpectedConditions.visibilityOf(keywordField));
        keywordField.clear();
        keywordField.sendKeys(designation);
        
        //exp new
        
        wait.until(ExpectedConditions.elementToBeClickable(experienceDropdown)).click();
        
    	WebElement expOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + exp + "']")));
        		
        expOption.click();

        
        wait.until(ExpectedConditions.elementToBeClickable(locationField)).click();
        locationField.sendKeys(location);

        WebElement locOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'suggestor')]//div[text()='" + location + "']")));
        locOption.click();

        // Search
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
        

    }

}

