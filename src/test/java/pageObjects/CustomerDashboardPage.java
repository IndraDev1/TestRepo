package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerDashboardPage {
	public WebDriver driver;

	public CustomerDashboardPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	By addNewCustomerButton = By.xpath("//button[@tabindex='0'][text()='Add New Customer']");
	
	public void clickOnAddNewCustomerButton()
	{
		driver.findElement(addNewCustomerButton).click();
	}


}
