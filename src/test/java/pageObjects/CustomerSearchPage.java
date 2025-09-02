package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomerSearchPage {

	public WebDriver driver;

	public CustomerSearchPage(WebDriver driver) {
		this.driver = driver;

	}

	By customerNameInSearchBox = By.xpath("//input[@placeholder='Enter Customer Name']");
	By submitButtonInSearchBox = By.xpath("//button[text()='Submit']");

	public void enterCustomerNameInSearchBox(String CustomerName) {
		WebElement element = driver.findElement(customerNameInSearchBox);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		//driver.findElement(customerNameInSearchBox).sendKeys(CustomerName);
	}

	public void clickOnSubmitButtonInSearchPage() {
		WebElement button = driver.findElement(submitButtonInSearchBox);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", button);
		js.executeScript("arguments[0].click();", button);

	}
}
