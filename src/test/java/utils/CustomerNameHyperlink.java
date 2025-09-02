package utils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomerNameHyperlink {
	
	public WebDriver driver;
	
	public CustomerNameHyperlink(WebDriver driver) {
		this.driver = driver;

	}

	public void clickOnCustomerNameHyperlink(String customerName) throws InterruptedException {
	    boolean textFound = false;

	    // Outer loop to navigate through pages
	    for (int i = 0; i <= 100; i++) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        // Scroll the outer scrollbar to the bottom of the page
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

	        // Find all customer name elements in the inner scrollable div
	        List<WebElement> elementsContainingCustomersName = driver.findElements(By.xpath(
	                "//div[@class='MuiDataGrid-cell--withRenderer MuiDataGrid-cell MuiDataGrid-cell--textLeft MuiDataGrid-withBorderColor'][@aria-colindex='1']"));

	        // Initialize the count to track how many elements have been checked
	        int count = 0;

	        while (count < elementsContainingCustomersName.size()) {
	            // Iterate through the elements to find the desired customer name
	            for (int j = count; j < elementsContainingCustomersName.size(); j++) {
	                WebElement element = elementsContainingCustomersName.get(j);

	                // Check if the current element matches the customer name
	                if (element.getText().equals(customerName)) {
	                	Thread.sleep(5000);
	                    System.out.println("Element is: " + element.getText());
	                    element.click();  // Click on the customer name
	                    textFound = true;
	                    break;
	                }

	                count++;

	                // Scroll the inner scrollable area if 8 elements have been checked
	                if (count % 8 == 0 && count < elementsContainingCustomersName.size()) {
	                    WebElement innerScrollableElement = driver.findElement(By.xpath("//div[@class='MuiDataGrid-virtualScroller css-qvtrhg-MuiDataGrid-virtualScroller']")); // Replace with actual inner scroll element
	                    js.executeScript("arguments[0].scrollTop += arguments[0].offsetHeight;", innerScrollableElement);  // Scroll down the inner element
	                    Thread.sleep(1000);  // Add a delay for smooth scrolling
	                    break;  // Break to reload the updated elements after scrolling
	                }
	            }

	            if (textFound) {
	                break;
	            }

	            // Reload the updated inner elements after scrolling
	            elementsContainingCustomersName = driver.findElements(By.xpath(
	                "//div[@class='MuiDataGrid-cell--withRenderer MuiDataGrid-cell MuiDataGrid-cell--textLeft MuiDataGrid-withBorderColor'][@aria-colindex='1']"));
	        }

	        // If the text is found, break the outer loop
	        if (textFound) {
	            break;
	        }

	        // Scroll the outer scrollbar to the bottom again and click the next button
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

	        // Click the "Next" button to go to the next page
	        WebElement nextButton = driver.findElement(By.xpath("//button[@aria-label='Go to next page']"));
	        if (nextButton.isEnabled()) {
	            nextButton.click();
	            Thread.sleep(5000);  // Wait for the next page to load
	        } else {
	            System.out.println("Reached the last page, Customer not found.");
	            break;
	        }
	    }
	}



}