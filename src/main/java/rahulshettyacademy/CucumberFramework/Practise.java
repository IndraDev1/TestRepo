package rahulshettyacademy.CucumberFramework;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Practise {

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
        
//        
//        //List<WebElement> elements = driver.findElements(By.xpath("//div[@class='MuiDataGrid-columnHeader MuiDataGrid-columnHeader--sortable MuiDataGrid-withBorderColor']"));
//        List<WebElement> elements = driver.findElements(By.xpath("//label[@class='MuiFormLabel-root MuiInputLabel-root MuiInputLabel-animated MuiFormLabel-colorPrimary MuiInputLabel-root MuiInputLabel-animated css-1842d3e-MuiFormLabel-root-MuiInputLabel-root']"));
//        // Print the number of elements found
//        System.out.println("Number of elements found: " + elements.size());
//
//        // Iterate through the list and print each element's text or attribute
//        for (WebElement element : elements) {
//            // Print the text of each element
//            System.out.println("Element text: " + element.getText());
//
//            // Optionally, print an attribute of each element, like the href of a link
//           // System.out.println("Element href: " + element.getAttribute("href"));
//        }
        
        
        // PAGINATION CODE
        
        boolean textFound = false;

        while (true) {
        	 JavascriptExecutor js = (JavascriptExecutor) driver;
        	 js.executeScript("window.scrollTo(0, 0);");
            // Find all rows in the table
            List<WebElement> rows = driver.findElements(By.xpath("//label[@class='MuiFormLabel-root MuiInputLabel-root MuiInputLabel-animated MuiFormLabel-colorPrimary MuiInputLabel-root MuiInputLabel-animated css-1842d3e-MuiFormLabel-root-MuiInputLabel-root']"));

            // Iterate through the rows to find the text
            for (WebElement row : rows) {
                if (row.getText().contains("RONALDO")) {  
                    System.out.println("Text found: " + row.getText());
                    //row.click();
                    //Thread.sleep(10000);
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
