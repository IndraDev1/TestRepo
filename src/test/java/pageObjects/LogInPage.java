package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogInPage {
	public WebDriver driver;

	public LogInPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	By username = By.xpath("//input[@id=':r0:']");
	By password = By.xpath("//input[@id='outlined-adornment-password']");
	By loginClick = By.xpath("//button[@type='submit']");
	
	public void enterUsername(String Username)
	{
		driver.findElement(username).sendKeys(Username);
	}
	
	public void enterPassword(String Password)
	{
		driver.findElement(password).sendKeys(Password);
	}
	
	
	public void clickOnLogin()
	{
		driver.findElement(loginClick).click();
	}
}
