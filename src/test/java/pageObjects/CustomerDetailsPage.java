package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CustomerDetailsPage {
	
	public WebDriver driver;


	public CustomerDetailsPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	By customerNameInDetailsPage = By.xpath("//div/input[@placeholder='Enter Customer Name']");
	By customerIdInDetailsPage  = By.xpath("//div/input[@placeholder='Enter Customer ID']");
	By businessNameInDetailsPage  = By.xpath("//div/input[@placeholder='Enter Business Name']");
	By phonenumberInDetailsPage  = By.xpath("//div/input[@placeholder='Enter Phone Number']");
	By emailIdInDetailsPage  = By.xpath("//div/input[@placeholder='Enter Email']");
	By statusInDetailsPage  = By.xpath("//div/input[@id=':ric:']");
	By billingAddress1InDetailsPage  = By.xpath("(//div/input[@placeholder='Please Enter Address Line 1'])[1]");
	By billingAddress2InDetailsPage  = By.xpath("(//div/input[@placeholder='Please Enter Address Line 2'])[1]");
	By billingZipCodeInDetailsPage  = By.xpath("(//div/input[@placeholder='Enter Zip'])[1]");
	By billingCityInDetailsPage = By.xpath("//div/input[@id=':rig:']");
	By billingStateInDetailsPage  = By.xpath("//div/input[@id=':rih:']");
	By billingCountryInDetailsPage  = By.xpath("//div/input[@id='bblCntry']");
	By sameAsBillingInDetailsPage  = By.xpath("//input[@class='PrivateSwitchBase-input css-1m9pwf3']");
	By shippingAddress1InDetailsPage  = By.xpath("(//div/input[@placeholder='Please Enter Address Line 1'])[2]");
	By shippingAddress2InDetailsPage  = By.xpath("(//div/input[@placeholder='Please Enter Address Line 2'])[2]");
	By shippingZipCodeInDetailsPage = By.xpath("(//div/input[@placeholder='Enter Zip'])[2]");
	By shippingCityInDetailsPage= By.xpath("//div/input[@id=':rin:']");
	By shippingStateInDetailsPage= By.xpath("//div/input[@id=':rio:']");
	By shippingCountryInDetailsPage = By.xpath("//div/input[@id='state']");
	By saveButton= By.xpath("//button[text()='Save']");
	By editButton= By.xpath("//button[text()='Edit']");
	By cancelButton= By.xpath("//button[text()='Cancel']");
	By reactivate= By.xpath("//button[text()='Reactivate']");
	By deactivate= By.xpath("//button[text()='Deactivate']");
	By customerDetailsPopUpText= By.xpath("//div[@class='MuiAlert-message css-1pxa9xg-MuiAlert-message']");
	By okButtonInPopUp= By.xpath("//button[text()='Ok']");
	
	public void clickOnSaveButton()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		driver.findElement(saveButton).click();
	}
	
	public void clickOnOkButton()
	{
		driver.findElement(okButtonInPopUp).click();
	}
	
	public void verifySuccessfulCustomerDetailsText() {
		// Expected text
		String expectedText = "Success\nCustomer details updated successfully";
		expectedText.trim();

		WebElement ele = driver.findElement(customerDetailsPopUpText);
		String actualText = ele.getText().trim();

		// Assert the text
		Assert.assertEquals(actualText, expectedText, "Text does not match!");
	}
	
	public void clickOnEditButton()
	{
		driver.findElement(editButton).click();
	}
	
	public void clickOnCancelButton()
	{
		driver.findElement(cancelButton).click();
	}
	
	public void clickOnReactivateButton()
	{
		driver.findElement(reactivate).click();
	}
	
	public void clickOnDeactivateButton()
	{
		driver.findElement(deactivate).click();
	}
	
	public void enterCustomerNameInDetailsPage(String CustomerNameInDetailsPage)
	{
		driver.findElement(customerNameInDetailsPage).sendKeys(CustomerNameInDetailsPage);
	}
	
	public void enterCustomerIdInDetailsPage(String CustomerIdInDetailsPage)
	{
		driver.findElement(customerIdInDetailsPage).sendKeys(CustomerIdInDetailsPage);
	}
	
	public void enterBusinessNameInDetailsPage(String BusinessNameInDetailsPage)
	{
		driver.findElement(businessNameInDetailsPage).sendKeys(BusinessNameInDetailsPage);
	}
	
	public void enterPhonenumberInDetailsPage(String PhonenumberInDetailsPage)
	{
		driver.findElement(phonenumberInDetailsPage).sendKeys(PhonenumberInDetailsPage);
	}
	
	public void enterEmailIdInDetailsPage(String EmailIdInDetailsPage)
	{
		driver.findElement(emailIdInDetailsPage).sendKeys(EmailIdInDetailsPage);
	}
	
	public void enterBillingAddress1InDetailsPage(String BillingAddress1InDetailsPage)
	{
		driver.findElement(billingAddress1InDetailsPage).sendKeys(BillingAddress1InDetailsPage);
	}
	
	public void enterBillingAddress2InDetailsPage(String BillingAddress2InDetailsPage)
	{
		driver.findElement(billingAddress2InDetailsPage).sendKeys(BillingAddress2InDetailsPage);
	}
	
	public void enterBillingZipCodeInDetailsPage(String BillingZipCodeInDetailsPage)
	{
		driver.findElement(billingZipCodeInDetailsPage).sendKeys(BillingZipCodeInDetailsPage);
	}
	
	public void enterShippingAddress1InDetailsPage(String ShippingAddress1InDetailsPage)
	{
		driver.findElement(shippingAddress1InDetailsPage).sendKeys(ShippingAddress1InDetailsPage);
	}
	
	public void enterShippingZipCodeInDetailsPage(String ShippingZipCodeInDetailsPage)
	{
		driver.findElement(shippingZipCodeInDetailsPage).sendKeys(ShippingZipCodeInDetailsPage);

	}
	
	public void enterShippingAddress2InDetailsPage(String ShippingAddress2InDetailsPage)
	{
		driver.findElement(shippingAddress2InDetailsPage).sendKeys(ShippingAddress2InDetailsPage);
	}
	
	
	
	public void clickOnSameAsBillingInDetailsPage()
	{
	       
	       WebElement element= driver.findElement(sameAsBillingInDetailsPage);
	       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	       
	       String script = "var evt = document.createEvent('MouseEvents');" +
	                "evt.initEvent('click', true, true);" +
	                "arguments[0].dispatchEvent(evt);";
	        ((JavascriptExecutor) driver).executeScript(script, element);
	        
		 //driver.findElement(sameAsBillingInDetailsPage).click();
	}
	
	

}
