package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.HomePage;
import utils.TestContextSetup;

public class homePageStepDefinition {

	WebDriver driver;
	String homePageProductName;
	String offerPageProductName;
	TestContextSetup testContextSetup;
	HomePage hp;

	public homePageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		 this.hp = testContextSetup.pageObjectManager.getHomepage();
	}

	@Given("User is on home page of Greencart")
	public void user_is_on_home_page_of_greencart() 
	{
		Assert.assertTrue(hp.getTittleHomePage().contains("GreenKart"));
		System.out.println("User is on GreenCart Home page.");
	}

	@When("^User Search for (.+) on home page and get the complete product name$")
	public void user_search_for_on_home_page_and_get_the_complete_product_name(String Productname)
			throws InterruptedException {
		hp.searchItem(Productname);
		Thread.sleep(2000);
		testContextSetup.homePageProductName = hp.getProductName().split("-")[0].trim();
		System.out.println(testContextSetup.homePageProductName + " is the product name on home page.");
	}
	
	@When("Added {int} items of the selected product to cart")
	public void Added_items_product(int quantity)
	{
		hp.incrementQuantity(quantity);
		hp.addToCart();
	}

}
