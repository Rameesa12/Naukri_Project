package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DOB_page {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//div[contains(@class,'nI-gNb-drawer')]")
    WebElement profileIcon;

    @FindBy(xpath = "//a[contains(text(), 'View & Update Profile')]")
    WebElement viewProfile;

    @FindBy(xpath = "//span[contains(@class,'widgetTitle') and contains(text(),'Personal details')] /following::span[contains(@class,'icon') and contains(@class,'edit')]")
    WebElement editIcon;
    
    @FindBy(id = "//input[contains(@class,'srchTxt') and @placeholder='DD']")   
    WebElement dayDropdown;

    @FindBy(id = "//input[contains(@class,'srchTxt') and @placeholder='MM']") 
    WebElement monthDropdown;

    @FindBy(id = "//input[contains(@class,'srchTxt') and @placeholder='YYYY']")  
    WebElement yearDropdown;

    @FindBy(xpath = "//button[@type=\"button\" and @id=\"savePersonalDetailsBtn\"]") 
    WebElement saveBtn;


    public DOB_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openDOBEdit() {
    	
        wait.until(ExpectedConditions.elementToBeClickable(profileIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewProfile)).click();
        wait.until(ExpectedConditions.elementToBeClickable(editIcon)).click();

    }
    
    public void selectDOB(String day, String month, String year) {
    	wait.until(ExpectedConditions.visibilityOf(dayDropdown)).clear();
        dayDropdown.sendKeys(day);

        monthDropdown.clear();
        monthDropdown.sendKeys(month);

        yearDropdown.clear();
        yearDropdown.sendKeys(year);
    }
    
    public void saveDOB() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
    }

    // Full workflow
    public void updateDOB(String day, String month, String year) {
        openDOBEdit();
        selectDOB(day, month, year);
        saveDOB();
    }
    
}
