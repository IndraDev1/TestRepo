package stepDefinitions;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.AddNewCustomerPage;
import pageObjects.CommerceConnectDashboardPage;
import pageObjects.CustomerDashboardPage;
import pageObjects.CustomerDetailsPage;
import pageObjects.CustomerSearchPage;
import pageObjects.LogInPage;
import pageObjects.VTPaymentScreen;
import pageObjects.WalletDashboardPage;
import utils.CSVDataReader;
import utils.DataGenerator;
import utils.PDFReader;
import utils.PDFUtils;
import utils.TestContextSetup;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogInPageStepDefinition {

	public WebDriver driver;
	public String LogInPageStepDefinition;
	public LogInPage loginPage;
	public CommerceConnectDashboardPage commerceConnectDashboardPage;
	public CustomerDashboardPage customerDashboardPage;
	public AddNewCustomerPage addNewCustomerPage;
	public CustomerDetailsPage customerDetailsPage;
	public CustomerSearchPage customerSearchPage;
	public WalletDashboardPage walletDashboardPage;
	public VTPaymentScreen VTPaymentPage;
	TestContextSetup testContextSetup;
	public String paymentId;
	public String transactionId;
	public String transactionAmount;

	private Map<String, String> testData;

	String uniqueCustomerId = DataGenerator.generateCustomerId();
	String uniqueCustomerName = DataGenerator.generateCustomerName();

	
	private static final Logger logger = LogManager.getLogger(LogInPageStepDefinition.class);
	
	public LogInPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		this.loginPage = testContextSetup.pageObjectManager.getLogInPage();
		this.commerceConnectDashboardPage = testContextSetup.pageObjectManager.getCommerceConnectDashboardPage();
		this.customerDashboardPage = testContextSetup.pageObjectManager.getCustomerDashboardPage();
		this.addNewCustomerPage = testContextSetup.pageObjectManager.getAddNewCustomerPage();
		this.customerDetailsPage = testContextSetup.pageObjectManager.getCustomerDetailsPage();
		this.walletDashboardPage = testContextSetup.pageObjectManager.getWalletDashboardPage();
		this.VTPaymentPage = testContextSetup.pageObjectManager.getVTPaymentPage();
		this.customerSearchPage = testContextSetup.pageObjectManager.getCustomerSearchPage();

	}

	@Given("User is on the Home page")
	public void user_is_on_the_home_page() {
		logger.info("User is on the Home Page");
		//System.out.println("User is on the Home Page");
	}

	@And("^user enters \"([^\"]*)\" and \"([^\"]*)\"$")
	public void user_enters_and_pass123(String username, String password) throws InterruptedException {
		logger.info("Entering Username......");
		loginPage.enterUsername(username);
		logger.info("Entering Password......");
		loginPage.enterPassword(password);
		Thread.sleep(10000);
	}

	@Then("user clicks on login button")
	public void user_clicks_on_login_button() throws InterruptedException {
		logger.info("Clicking on Login Button......");
		loginPage.clickOnLogin();
		Thread.sleep(10000);
	}

	@Then("I fill the form for {string}")
	public void i_fill_the_form_for(String testcaseId) throws InterruptedException, AWTException {

		testData = CSVDataReader.getTestData(testcaseId);
		logger.info("Clicking on Customer Link......");
		commerceConnectDashboardPage.clickOnCustomerClick();
		//logger.info("Clicking on Customer Add Link......");
		//commerceConnectDashboardPage.clickOnCustomerAddClick();
		logger.info("Clicking on Customer Add New customer Button......");
		customerDashboardPage.clickOnAddNewCustomerButton();
		logger.info("Entering Customer Name......");
		addNewCustomerPage.enterCustomerName(testData.get("Customer Name").replace("CUSTOMER_NAME", uniqueCustomerName));
		logger.info("Entering Customer Id......");
		addNewCustomerPage.enterCustomerId(testData.get("Customer Id").replace("CUSTOMER_ID", uniqueCustomerId));
		logger.info("Entering Business Name......");
		addNewCustomerPage.enterBusinessName(testData.get("Business Name"));
		logger.info("Entering Phone Number......");
		addNewCustomerPage.enterPhonenumber(testData.get("Phone Number"));
		addNewCustomerPage.enterEmailId(testData.get("Email Id"));
		addNewCustomerPage.enterBillingAddress1(testData.get("Billing Address1"));
		addNewCustomerPage.enterBillingAddress2(testData.get("Billing Address2"));
		addNewCustomerPage.enterBillingZipCode(testData.get("Billing ZipCode"));
		Thread.sleep(10000);
		addNewCustomerPage.enterBillingCountry(testData.get("Billing Country"));
		Thread.sleep(10000);
		addNewCustomerPage.enterShippingAddress1(testData.get("Shipping Address1"));
		addNewCustomerPage.enterShippingAddress2(testData.get("Shipping Address2"));
		addNewCustomerPage.enterShippingZipCode(testData.get("Shipping ZipCode"));
		addNewCustomerPage.enterShippingCountry(testData.get("Shipping Country"));
		Thread.sleep(10000);
		addNewCustomerPage.clickOnSubmit();
		Thread.sleep(10000);
		//addNewCustomerPage.verifyNewCustomerAddedSuccessText();
		//addNewCustomerPage.verifyNewCustomerAddedText();
		//addNewCustomerPage.clickOnOkButton();
		Thread.sleep(10000);
	}

	@Then("I edit the Customer Details for {string}")
	public void i_edit_the_customer_details_for(String testcaseId) throws InterruptedException {

		testData = CSVDataReader.getTestData(testcaseId);
		//testContextSetup.customerNameHyperlink.clickOnCustomerNamehyperlink(uniqueCustomerName);
		
		customerSearchPage.enterCustomerNameInSearchBox(uniqueCustomerName);
		customerSearchPage.clickOnSubmitButtonInSearchPage();
		testContextSetup.customerNameHyperlink.clickOnCustomerNameHyperlink(uniqueCustomerName);
		
		Thread.sleep(5000);
		customerDetailsPage.clickOnEditButton();
		System.out.println("Edit button is clicked");
		Thread.sleep(5000);
		customerDetailsPage.clickOnSameAsBillingInDetailsPage();
		System.out.println("Checkbox is clicked");
		Thread.sleep(1000);
		customerDetailsPage.clickOnSaveButton();
		System.out.println("Save button is clicked");
		Thread.sleep(5000);
		//customerDetailsPage.verifySuccessfulCustomerDetailsText();
		//customerDetailsPage.clickOnOkButton();
		Thread.sleep(5000);
	}

	@Then("I add a credit card in the wallet for {string}")
	public void i_add_a_credit_card_in_the_wallet_for(String testcaseId) throws InterruptedException {

		testData = CSVDataReader.getTestData(testcaseId);
		//testContextSetup.customerNameHyperlink.clickOnCustomerNameHyperlink(uniqueCustomerName);
		
		customerSearchPage.enterCustomerNameInSearchBox(uniqueCustomerName);
		customerSearchPage.clickOnSubmitButtonInSearchPage();
		testContextSetup.customerNameHyperlink.clickOnCustomerNameHyperlink(uniqueCustomerName);
		Thread.sleep(5000);
		
		walletDashboardPage.clickOnWalletTab();
		walletDashboardPage.clickOnAddNewPayment();
		walletDashboardPage.enterCardNumber(testData.get("Credit Card Number_1"));
		walletDashboardPage.enterExpirationDate(testData.get("Credit Card Expiration Date_1"));
		walletDashboardPage.enterCVV(testData.get("Credit Card CVV_1"));
		walletDashboardPage.enterNickName(testData.get("Credit Card Nickname_1"));
		walletDashboardPage.clickOnSavebutton();
		Thread.sleep(5000);
		//walletDashboardPage.verifyNewWalletAddedText();
		//walletDashboardPage.clickOnOkButtonInCardAdditionPopup();
		Thread.sleep(5000);
		walletDashboardPage.clickOnEditButton();
		Thread.sleep(20000);
		walletDashboardPage.editExpirationDate(testData.get("Credit Card Expiration Date Edit_1"));
		Thread.sleep(5000);
		walletDashboardPage.clickOnSaveButtonAfterEditingAWallet();
		Thread.sleep(5000);
		//walletDashboardPage.verifySuccessfulWalletEditText();
		//walletDashboardPage.clickOnOkButtonInCardEditPopup();
		Thread.sleep(5000);

	}

	@Then("I initiate a payment using customer wallet for {string}")
	public void i_initiate_a_payment_using_customer_wallet_for(String testcaseId)
			throws InterruptedException, IOException {

		testData = CSVDataReader.getTestData(testcaseId);
		walletDashboardPage.clickOnMakePayment();
		// VTPaymentPage.enterTerminalId(testData.get("Terminal ID"));
		VTPaymentPage.enterSecurityCVV(testData.get("Security CVV"));
		VTPaymentPage.enterAmount(testData.get("Amount"));
		// VTPaymentPage.enterInvoiceNumber(testData.get("Invoice Number"));
		//VTPaymentPage.enterPhoneNumber(testData.get("Phone Number VT Page"));
		// VTPaymentPage.enterBillingCountry(testData.get("Billing Country_VT Page"));
		//VTPaymentPage.clickOnSameAsBillingCheckbox();
		VTPaymentPage.clickOnSubmitbutton();
		Thread.sleep(10000);
		paymentId = VTPaymentPage.getPaymentId();
		System.out.println("Payment ID is: " + paymentId.trim());
		transactionId = VTPaymentPage.getTransactionId();
		System.out.println("Transaction ID is: " + transactionId.trim());
		transactionAmount = VTPaymentPage.getTransactionAmount();
		System.out.println("Transaction Amount is: " + transactionAmount.trim());
		VTPaymentPage.clickOnDownloadCustomerCopy();
		VTPaymentPage.clickOnDownloadMerchantCopy();
		VTPaymentPage.clickOnOkButtonInPopup();
		Thread.sleep(10000);
		List<File> recentPDFs = PDFUtils.getLastTwoFiles();

		if (recentPDFs != null && recentPDFs.size() == 2) {
			String CustomerPDFText = PDFReader.extractTextFromPDF(recentPDFs.get(0));
			String MerchantPDFText = PDFReader.extractTextFromPDF(recentPDFs.get(1));

			String expectedPaymentId = paymentId;
			String expectedTransactionId = transactionId;
			String expectedAmount = transactionAmount;
			
			String actualPaymentIdCustomerPDF = PDFUtils.extractValue(CustomerPDFText, "Payment ID:");
			System.out.println("Actual Payment ID in PDF is: " + actualPaymentIdCustomerPDF.trim());
			String actualTransactionIdCustomerPDF = PDFUtils.extractValue(CustomerPDFText, "Transaction ID:");
			System.out.println("Actual Transaction ID in PDF is: " + actualTransactionIdCustomerPDF.trim());
			String actualTransactionAmountCustomerPDF = PDFUtils.extractValue(CustomerPDFText, "Total Amount:");
			System.out.println("Actual Transaction Amount in PDF is: " + actualTransactionAmountCustomerPDF.trim());
			Assert.assertEquals(actualPaymentIdCustomerPDF, expectedPaymentId, "Payment ID in Customer PDF does not match.");
			Assert.assertEquals(actualTransactionIdCustomerPDF, expectedTransactionId, "Transaction ID in Customer PDF does not match.");
			Assert.assertEquals(actualTransactionAmountCustomerPDF, expectedAmount, "Transaction Amount in Customer PDF does not match.");
			
		} else {
			Assert.fail("Could not find the PDF files to validate.");
		}
	}

}
