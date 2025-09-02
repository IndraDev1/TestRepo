package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class VTPaymentScreen {

	public WebDriver driver;

	public VTPaymentScreen(WebDriver driver) {
		this.driver = driver;

	}

	By terminalId = By.xpath("//input[@placeholder='Terminal Id']");
	By securityCVV = By.xpath("//input[@placeholder='Enter Security Code']");
	By amount = By.xpath(
			"(//input[@class='MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputSizeSmall MuiInputBase-inputAdornedStart css-1xew3n3-MuiInputBase-input-MuiOutlinedInput-input'])[1]");
	By invoiceNumber = By.xpath("//input[@placeholder='Enter Invoice Number']");
	By phoneNumber = By.xpath("(//input[@placeholder='Enter Phone Number'])[1]");
	By billingCountry = By.xpath("(//input[@id='state'])[1]");
	By sameAsBilling = By.xpath("(//input[@class='PrivateSwitchBase-input css-1m9pwf3'][@type='checkbox'])[4]");
	By submitbutton = By.xpath("//button[@type='button'][text()='Submit']");
	By okbutton = By.xpath("//button[text()='Ok']");
	By transactionSuccessfulMsg = By.xpath("//label[text()='Transaction Successful']");
	By paymentIdCapture = By.xpath("//label[text()='Payment ID : ']/following :: label[1]");
	By TransactionInPopup = By.xpath("//label[text()='Payment ID : ']/following :: label[3]");
	By downloadCustomerCopy = By.xpath("//button[text()='Download Customer Copy']");
	By downloadMerchantCopy = By.xpath("//button[text()='Download Merchant Copy']");
	By AmountInPopup = By.xpath("//label[text()='Payment ID : ']/following :: label[5]");

	public void clickOnOkButtonInPopup() {

		driver.findElement(okbutton).click();
	}

	public void clickOnDownloadCustomerCopy() {

		driver.findElement(downloadCustomerCopy).click();
	}

	public void clickOnDownloadMerchantCopy() {

		driver.findElement(downloadMerchantCopy).click();
	}

	public String getPaymentId() {

		String paymentId = driver.findElement(paymentIdCapture).getText();

		return paymentId;

	}

	public String getTransactionId() {

		String transactionId = driver.findElement(TransactionInPopup).getText();

		return transactionId;

	}
	
	public String getTransactionAmount() {

		String transactionAmount = driver.findElement(AmountInPopup).getText();

		return transactionAmount;

	}
	
	public void enterTerminalId(String TerminalId) {
		driver.findElement(terminalId).sendKeys(TerminalId);
	}

	public void enterSecurityCVV(String SecurityCVV) {
		driver.findElement(securityCVV).sendKeys(SecurityCVV);
	}

	public void enterAmount(String Amount) {
		driver.findElement(amount).sendKeys(Amount);
	}

	public void enterInvoiceNumber(String InvoiceNumber) {
		driver.findElement(invoiceNumber).sendKeys(InvoiceNumber);
	}

	public void enterPhoneNumber(String PhoneNumber) {
		driver.findElement(phoneNumber).sendKeys(PhoneNumber);
	}

	public void enterBillingCountry(String BillingCountry) throws InterruptedException {
		// driver.findElement(billingCountry).sendKeys(BillingCountry);
		WebElement element = driver.findElement(billingCountry);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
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

//        js.executeScript(
//                "var marker = document.createElement('div');" +
//                "marker.style.position = 'absolute';" +
//                "marker.style.left = '" + clickX + "px';" +
//                "marker.style.top = '" + clickY + "px';" +
//                "marker.style.width = '20px';" +
//                "marker.style.height = '20px';" +
//                "marker.style.backgroundColor = 'rgba(255, 0, 0, 0.5)';" + // Semi-transparent red
//                "marker.style.border = '2px solid red';" +
//                "marker.style.zIndex = '10000';" +
//                "document.body.appendChild(marker);"
//            );

		Actions actions = new Actions(driver);
		actions.moveToElement(element, width / 2, height).moveByOffset(0, offsetBelow).click().perform();
	}

	public void clickOnSameAsBillingCheckbox() {

		WebElement element = driver.findElement(sameAsBilling);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

		String script = "var evt = document.createEvent('MouseEvents');" + "evt.initEvent('click', true, true);"
				+ "arguments[0].dispatchEvent(evt);";
		((JavascriptExecutor) driver).executeScript(script, element);
		// driver.findElement(sameAsBilling).click();
	}

	public void clickOnSubmitbutton() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Scroll to the bottom of the webpage
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		driver.findElement(submitbutton).click();
	}

}
