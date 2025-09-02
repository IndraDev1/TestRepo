package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	
	public LandingPage landingPage;
	public OffersPage offersPage;
	public WebDriver driver;
	public CheckoutPage checkoutPage;
	public LogInPage loginPage;
	public CommerceConnectDashboardPage commerceConnectDashboardPage;
	public CustomerDashboardPage customerDashboardPage;
	public AddNewCustomerPage addNewCustomerPage;
	public CustomerDetailsPage customerDetailsPage;
	public WalletDashboardPage walletDashboardPage;
	public VTPaymentScreen VTPaymentPage;
	public CustomerSearchPage customerSearchPage;
	
	public PageObjectManager(WebDriver driver)
	{
		this.driver = driver;
	}

	
	
	public LandingPage getLandingPage()
	{
	
	 landingPage= new LandingPage(driver);
	 return landingPage;
	}
	
	public OffersPage OffersPage()
	{
		offersPage = new OffersPage(driver);
		return offersPage;
	}
	
	public CheckoutPage getCheckoutPage()
	{
		checkoutPage = new CheckoutPage(driver);
		return checkoutPage;
	}
	public LogInPage getLogInPage()
	{
		loginPage = new LogInPage(driver);
		return loginPage ;
	}
	
	public CommerceConnectDashboardPage getCommerceConnectDashboardPage()
	{
		commerceConnectDashboardPage = new CommerceConnectDashboardPage(driver);
		return commerceConnectDashboardPage ;
	}
	
	public CustomerDashboardPage getCustomerDashboardPage()
	{
		customerDashboardPage = new CustomerDashboardPage(driver);
		return customerDashboardPage ;
	}
	
	public AddNewCustomerPage getAddNewCustomerPage()
	{
		addNewCustomerPage = new AddNewCustomerPage(driver);
		return addNewCustomerPage ;
	}
	
	public CustomerDetailsPage getCustomerDetailsPage()
	{
		customerDetailsPage = new CustomerDetailsPage(driver);
		return customerDetailsPage ;
	}
	
	public CustomerSearchPage getCustomerSearchPage()
	{
		customerSearchPage = new CustomerSearchPage(driver);
		return customerSearchPage;
	}
	
	public WalletDashboardPage getWalletDashboardPage()
	{
		walletDashboardPage = new WalletDashboardPage(driver);
		return walletDashboardPage ;
	}
	
	public VTPaymentScreen getVTPaymentPage()
	{
		VTPaymentPage = new VTPaymentScreen(driver);
		return VTPaymentPage ;
	}
	
}
