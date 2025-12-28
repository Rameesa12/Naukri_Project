package page_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ResUpldPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//div[contains(@class,'nI-gNb-drawer')]")
    WebElement profileIcon;

    @FindBy(xpath = "//a[contains(text(), 'View & Update Profile')]")
    WebElement viewProfile;
    
    @FindBy(xpath = "//input[@value='Update resume']")
    WebElement updateResumeBtn;

    @FindBy(xpath = "//input[@type='file']")
    WebElement uploadResumeinput;

    public ResUpldPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void UploadResume(String filePath) {
    	
        wait.until(ExpectedConditions.elementToBeClickable(profileIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewProfile)).click();
        wait.until(ExpectedConditions.elementToBeClickable(updateResumeBtn)).click();
        
        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@type='file']")
                )
            );

            fileInput.sendKeys(filePath);
        
    }
    
    
}
