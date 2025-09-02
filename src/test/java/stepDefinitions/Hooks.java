package stepDefinitions;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;

public class Hooks {
TestContextSetup testContextSetup;

private static final Logger logger = LogManager.getLogger(Hooks.class);
	
	public Hooks(TestContextSetup testContextSetup)
	{
		logger.info("Testcase execution started");
		this.testContextSetup = testContextSetup;
		
	}
	@After
	public void AfterScenario() throws IOException
	{
		logger.info("Testcase execution completed");
		testContextSetup.testBase.WebDriverManager().quit();
		
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException
	{
		WebDriver driver =testContextSetup.testBase.WebDriverManager();
		if(scenario.isFailed())
		{
		//screenshot
		File sourcePath= 	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
		String failedStep = scenario.getName();
		scenario.attach(fileContent, "image/png", failedStep);
		
		}
		
	}
	
}
