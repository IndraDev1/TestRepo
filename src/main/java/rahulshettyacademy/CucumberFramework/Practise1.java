package rahulshettyacademy.CucumberFramework;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Practise1 {

	public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//src//test//resources//chromedriver1.exe");
        System.setProperty("webdriver.http.factory", "jdk-http-client");
        WebDriver driver = new ChromeDriver();
        driver.get("http://65.1.225.157:5570");
        driver.manage().window().maximize();
        System.out.println("Page title is: " + driver.getTitle());
        
        WebElement usernameField = driver.findElement(By.xpath("//input[@id=':r0:']"));
        usernameField.sendKeys("1908070556288465");

        // Find the password field and enter the password
        WebElement passwordField = driver.findElement(By.xpath("//input[@id='outlined-adornment-password']"));
        passwordField.sendKeys("pass123");

        // Find the login button and click on it
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='MuiListItemText-root css-cbtoxx-MuiListItemText-root'][text()='Customers']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[text()='Add']")).click();
        Thread.sleep(6000);
        

        boolean textFound = false;

        // For loop to navigate through pages until the text is found or no more pages
        for (int i=0;i<=100 ;i++ ) {  
        	
       	 JavascriptExecutor js = (JavascriptExecutor) driver;
       	 js.executeScript("window.scrollTo(0, 0);");
       	 
            List<WebElement> elementsContainingText = driver.findElements(By.xpath("//div[@class='MuiDataGrid-cell--withRenderer MuiDataGrid-cell MuiDataGrid-cell--textLeft MuiDataGrid-withBorderColor'][@aria-colindex='1']")); // Replace with the actual selector for the elements that might contain the text

            // Iterate through the elements to find the desired text
            for (WebElement element : elementsContainingText) {
                if (element.getText().equals("12212")) { // Replace "desired text" with the actual text you're searching for
                    // Locate the related element that contains the associated data
                    WebElement associatedElement = element.findElement(By.xpath("following-sibling::div[@aria-colindex='6']"));
                    String elementRequired= associatedElement.getText();
                    System.out.println("Desired text found. Associated value: " + elementRequired);
                	System.out.println("Element is :" + element.getText());
                    textFound = true;
                    break;
                }
            }

            // If text is found, break the outer loop
            if (textFound) {
                break;
            }

            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            //WebElement nextButton = driver.findElement(By.xpath("//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-colorInherit MuiIconButton-sizeMedium css-zylse7-MuiButtonBase-root-MuiIconButton-root']"));
            WebElement nextButton = driver.findElement(By.xpath("//button[@aria-label='Go to next page']"));
          
            if (nextButton.isEnabled()) {
                nextButton.click();
                Thread.sleep(5000);
                
                // Optionally, wait for the next page to load (explicit wait)
                // WebDriverWait wait = new WebDriverWait(driver, 10);
                // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/tbody/tr")));
            } else {
                System.out.println("Reached the last page, text not found.");
                break;
            }
        }

        driver.quit();

	}

}
