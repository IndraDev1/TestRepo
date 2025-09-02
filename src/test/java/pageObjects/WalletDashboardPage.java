package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class WalletDashboardPage {

	public WebDriver driver;

	public WalletDashboardPage(WebDriver driver) {
		this.driver = driver;

	}

	By walletTabClick = By.xpath("//label[text()='Wallet']");
	By clickOnAddNewPayment = By.xpath("//button[text()='Add New Payment']");
	By enterCardNumber = By.xpath("//input[@placeholder='Enter Card Number']");
	By enterExpirationDate = By.xpath("//input[@placeholder='MM/YY']");
	By enterCVV = By.xpath("//input[@placeholder='Enter CVV']");
	By enterNickname = By.xpath("//input[@placeholder='Enter Nickname']");
	By selectMakeDefaultPaymentCheckbox = By
			.xpath("//input[@class='PrivateSwitchBase-input css-1m9pwf3'][@type='checkbox']");
	By clickOnSavebutton = By.xpath("//button[text()='Save']");
	By clickOnCancelbutton = By.xpath("//button[text()='Cancel']");
	By clickOnMakePaymentButton = By.xpath("//button[text()='Make Payment']");
	By clickOnDeleteButton = By.xpath("//button[text()='Delete']");
	By clickOnEditButton = By.xpath("//button[text()='Edit']");
	By clickOnSaveButtonAfterEditingAWallet = By.xpath("//button[text()='Save']");
	By editExpirationDate = By.xpath("//input[@placeholder='MM/YY']");
	By clickOnYesInDeletePopup = By.xpath("//button[text()='Yes']");
	By clickOnCancelInDeletePopup = By.xpath("//button[text()='Cancel']");
	By okButtonInCardAdditionPopup = By.xpath("//button[text()='Ok']");
	By successMessageInCardAdditionPopup = By.xpath("//div[@class='MuiAlert-message css-1pxa9xg-MuiAlert-message']");
	By okButtonInCardEditPopup = By.xpath("//button[text()='Ok']");
	By successMessageInCardEditPopup = By.xpath("//div[@class='MuiAlert-message css-1pxa9xg-MuiAlert-message']");
	By makePaymentClick =By.xpath("//button[text()='Make Payment']");

	public void clickOnWalletTab() {
		driver.findElement(walletTabClick).click();
	}
	
	public void clickOnMakePayment() {
		driver.findElement(makePaymentClick).click();
	}

	public void verifyNewWalletAddedText() {
		// Expected text
		String expectedText = "Success\nNew payment added successfully";
		expectedText.trim();

		WebElement ele = driver.findElement(successMessageInCardAdditionPopup);
		String actualText = ele.getText().trim();

		// Assert the text
		Assert.assertEquals(actualText, expectedText, "Text does not match!");
	}

	public void verifySuccessfulWalletEditText() {
		// Expected text
		String expectedText = "Success\nPayment details updated successfully";
		expectedText.trim();

		WebElement ele = driver.findElement(successMessageInCardEditPopup);
		String actualText = ele.getText().trim();

		// Assert the text
		Assert.assertEquals(actualText, expectedText, "Text does not match!");
	}

	public void clickOnOkButtonInCardAdditionPopup() {
		driver.findElement(okButtonInCardAdditionPopup).click();
	}

	public void clickOnOkButtonInCardEditPopup() {
		driver.findElement(okButtonInCardEditPopup).click();
	}

	public void clickOnAddNewPayment() {
		driver.findElement(clickOnAddNewPayment).click();
	}

	public void enterCardNumber(String CardNumber) {
		driver.findElement(enterCardNumber).sendKeys(CardNumber);
	}

	public void editExpirationDate(String ExpirationDate) {
		WebElement element = driver.findElement(editExpirationDate);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value = '';", element);

		// Set the value directly using native methods
		js.executeScript(
				"Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set.call(arguments[0], arguments[1]);",
				element, ExpirationDate);

		// Trigger input and change events to ensure the framework detects the change
		js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", element);
		js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);

//		driver.findElement(editExpirationDate).click();
//		driver.findElement(editExpirationDate).clear();
//		driver.findElement(editExpirationDate).sendKeys(ExpirationDate);
	}

	public void enterExpirationDate(String ExpirationDate) {
		driver.findElement(enterExpirationDate).sendKeys(ExpirationDate);
	}

	public void enterCVV(String CVV) {
		driver.findElement(enterCVV).sendKeys(CVV);
	}

	public void enterNickName(String NickName) {
		driver.findElement(enterNickname).sendKeys(NickName);
	}

	public void clickOnSavebutton() {

		driver.findElement(clickOnSavebutton).click();
	}

	public void clickOnCancelbutton() {
		driver.findElement(clickOnCancelbutton).click();
	}

	public void clickOnMakePaymentButton() {
		driver.findElement(clickOnMakePaymentButton).click();
	}

	public void clickOnDeleteButton() {
		driver.findElement(clickOnDeleteButton).click();
	}

	public void clickOnEditButton() {
		driver.findElement(clickOnEditButton).click();
	}

	public void clickOnSaveButtonAfterEditingAWallet() {
		WebElement saveButton = driver.findElement(clickOnSaveButtonAfterEditingAWallet);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);

		// driver.findElement(clickOnSaveButtonAfterEditingAWallet).click();
	}

	public void clickOnYesInDeletePopup() {
		driver.findElement(clickOnYesInDeletePopup).click();
	}

	public void clickOnCancelInDeletePopup() {
		driver.findElement(clickOnCancelInDeletePopup).click();
	}

	public void selectMakeDefaultPaymentCheckbox() {
		driver.findElement(selectMakeDefaultPaymentCheckbox).click();
	}

}
