package pageObjects;

import org.openqa.selenium.Point;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

public class AddNewCustomerPage {
	public WebDriver driver;

	public AddNewCustomerPage(WebDriver driver) {
		this.driver = driver;

	}

	By customerName = By.xpath("//input[@placeholder='Enter Customer Name']");
	By customerId = By.xpath("//div/input[@placeholder='Enter Customer ID']");
	By businessName = By.xpath("//div/input[@placeholder='Enter Business Name']");
	By phonenumber = By.xpath("//input[@placeholder='Enter Phone']");
	By emailId = By.xpath("//div/input[@placeholder='Enter Email']");
	By status = By.xpath("//div/input[@id=':ric:']");
	By billingAddress1 = By.xpath("(//input[@placeholder='Enter Address Line 1'])[1]");
	By billingAddress2 = By.xpath("(//div/input[@placeholder='Enter Address Line 2'])[1]");
	By billingZipCode = By.xpath("(//div/input[@placeholder='Enter Zip'])[1]");
	By billingCity = By.xpath("//div/input[@id=':rig:']");
	By billingState = By.xpath("//div/input[@id=':rih:']");
	By billingCountry = By.xpath("//div/input[@id='bblCntry']");
	By sameAsBilling = By.xpath("//input[@type='checkbox']");
	By shippingAddress1 = By.xpath("(//div/input[@placeholder='Enter Address Line 1'])[2]");
	By shippingAddress2 = By.xpath("(//div/input[@placeholder='Enter Address Line 2'])[2]");
	By shippingZipCode = By.xpath("(//div/input[@placeholder='Enter Zip'])[2]");
	By shippingCity = By.xpath("//div/input[@id=':rin:']");
	By shippingState = By.xpath("//div/input[@id=':rio:']");
	By shippingCountry = By.xpath("(//input[@id='state'])[2]");
	By submit = By.xpath(
			"//button[text()='Save']");
	By close = By.xpath("//button[text()='Close']");
	By clickOnOkButton = By.xpath("//button[@tabindex='0'][text()='Ok']");
	By newCustomerAddedAlertMessage = By.xpath(
			"//div[text()='New Customer Successfully Added'][@class='MuiAlert-message css-1pxa9xg-MuiAlert-message']");
	By successAlertMessage = By.xpath("//div[text()='Success']");

	public void clickOnOkButton() {
		driver.findElement(clickOnOkButton).click();
	}

	public void enterBillingCountry(String BillingCountry) throws AWTException, InterruptedException {

		WebElement element = driver.findElement(billingCountry);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true); window.scrollBy(0, -100);", element);
         Thread.sleep(2000);
		 element.click();
		 Point location = element.getLocation();
         int x = location.getX();
         int y = location.getY();
         int width = element.getSize().getWidth();
         int height = element.getSize().getHeight();

         int offsetBelow = 10; 
         int clickX = x + width / 2; 
         int clickY = y + height + offsetBelow;
         
//         js.executeScript(
//                 "var marker = document.createElement('div');" +
//                 "marker.style.position = 'absolute';" +
//                 "marker.style.left = '" + clickX + "px';" +
//                 "marker.style.top = '" + clickY + "px';" +
//                 "marker.style.width = '20px';" +
//                 "marker.style.height = '20px';" +
//                 "marker.style.backgroundColor = 'rgba(255, 0, 0, 0.5)';" + // Semi-transparent red
//                 "marker.style.border = '2px solid red';" +
//                 "marker.style.zIndex = '10000';" +
//                 "document.body.appendChild(marker);"
//             );

         Actions actions = new Actions(driver);
         actions.moveToElement(element, width / 2, height)
         .moveByOffset(0, offsetBelow)
         .click()
         .perform();
	     
	}
	
	public void enterShippingCountry(String BillingCountry) throws AWTException, InterruptedException {

		WebElement element = driver.findElement(shippingCountry);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true); window.scrollBy(0, -100);", element);
         Thread.sleep(2000);
		 element.click();
         int width = element.getSize().getWidth();
         int height = element.getSize().getHeight();
         int offsetBelow = 10; 

         Actions actions = new Actions(driver);
         actions.moveToElement(element, width / 2, height)
         .moveByOffset(0, offsetBelow)
         .click()
         .perform();
	     
	}

	public void verifyNewCustomerAddedText() {
		// Expected text
		String expectedText = "Success\nNew Customer Successfully Added";
		expectedText.trim();

		WebElement ele = driver.findElement(newCustomerAddedAlertMessage);
		String actualText = ele.getText().trim();

		// Assert the text
		Assert.assertEquals(actualText, expectedText, "Text does not match!");
	}

	public void verifyNewCustomerAddedSuccessText() {
		// Expected text
		String expectedText = "Success";

		WebElement ele = driver.findElement(successAlertMessage);
		String actualText = ele.getText();

		// Assert the text
		Assert.assertEquals(actualText, expectedText, "Text does not match!");
	}

	public void enteShippingCountry(String ShippingCountry) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		driver.findElement(shippingCountry).sendKeys(ShippingCountry);
	}

	public void enterCustomerName(String CustomerName) {
		driver.findElement(customerName).sendKeys(CustomerName);
	}

	public void clickOnSubmit() {
		WebElement button = driver.findElement(submit);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", button);
		// driver.findElement(submit).click();
	}

	public void clickOnClose() {
		driver.findElement(close).click();
	}

	public void selectSameAsBillingCheckBox() {
		driver.findElement(sameAsBilling).click();
	}

	public void enterCustomerId(String CustomerId) {
		driver.findElement(customerId).sendKeys(CustomerId);
	}

	public void enterBusinessName(String BusinessName) {
		driver.findElement(businessName).sendKeys(BusinessName);
	}

	public void enterPhonenumber(String Phonenumber) {
		driver.findElement(phonenumber).sendKeys(Phonenumber);
	}

	public void enterEmailId(String EmailId) {
		driver.findElement(emailId).sendKeys(EmailId);
	}

	public void enterBillingAddress1(String BillingAddress1) {
		driver.findElement(billingAddress1).sendKeys(BillingAddress1);
	}

	public void enterBillingAddress2(String BillingAddress2) {
		driver.findElement(billingAddress2).sendKeys(BillingAddress2);
	}

	public void enterBillingZipCode(String BillingZipCode) {
		driver.findElement(billingZipCode).sendKeys(BillingZipCode);
	}

	public void enterShippingAddress1(String ShippingAddress1) {
		driver.findElement(shippingAddress1).sendKeys(ShippingAddress1);
	}

	public void enterShippingAddress2(String ShippingAddress2) {
		driver.findElement(shippingAddress2).sendKeys(ShippingAddress2);
	}

	public void enterShippingZipCode(String ShippingZipCode) {
		driver.findElement(shippingZipCode).sendKeys(ShippingZipCode);
	}

}
