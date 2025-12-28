package page_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NaukiriLogin {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy (xpath="//a[@id='login_Layer']")WebElement login;
	@FindBy (xpath="//input[contains(@placeholder,'Email')]")WebElement username;
	@FindBy (xpath="//input[@type='password']")WebElement password;
	@FindBy (xpath="//button[contains(text(),'Login')]")WebElement loginbtn;
	
	public NaukiriLogin(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	
	public void login(String un,String pass) {
		
		wait.until(ExpectedConditions.elementToBeClickable(login)).click();

        wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(un);
        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pass);

        wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();

        // 🔑 MOST IMPORTANT LINE — WAIT FOR HOMEPAGE
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Jobs']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Jobs']")));
//		login.click();
//		username.sendKeys(un);
//		password.sendKeys(pass);
//		loginbtn.click();
	}
	
	public String urlValidation() {
		
		return (driver.getCurrentUrl());
	}
	

}
