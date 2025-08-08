package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.OfferPage;
import pageObjects.PageObjectManager;

public class TestContextSetup {
	
	public WebDriver driver;
	public String homePageProductName;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;
	public OfferPage offerPage;
	
	public TestContextSetup() throws IOException
	{
		testBase = new TestBase();
		pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
		genericUtils = new GenericUtils(testBase.WebDriverManager());
		offerPage = new OfferPage(testBase.WebDriverManager());
		
	}

}
