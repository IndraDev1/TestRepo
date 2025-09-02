package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommerceConnectDashboardPage {
	
	public WebDriver driver;

	public CommerceConnectDashboardPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	By customerClick = By.xpath("//div[text()='Customers']");
	By customerAddClick = By.xpath("//div[text()='Add'][@class='MuiListItemText-root css-1arhtwy-MuiListItemText-root']");
	
	public void clickOnCustomerClick()
	{
		driver.findElement(customerClick).click();
	}
	
	public void clickOnCustomerAddClick()
	{
		driver.findElement(customerAddClick).click();
	}
	
	

}
