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
import pageObjects.OfferPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class offerPageStepDefinition {

	String offerPageProductName;
	TestContextSetup testContextSetup;
	PageObjectManager pageObjectmanager;

	public offerPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

	public void switchToOfferPage() {
		HomePage hp = testContextSetup.pageObjectManager.getHomepage();
		hp.goToTopDealspage();
		testContextSetup.genericUtils.SwitchWindowToChild();

	}

	@Then("^User search for (.+) on offer page and get the complete product name$")
	public void user_search_for_on_offer_page_and_get_the_complete_product_name(String Productname)
			throws InterruptedException {

		switchToOfferPage();
		OfferPage offerPage = testContextSetup.pageObjectManager.OfferPage();
		testContextSetup.offerPage.searchItem(Productname);
		Thread.sleep(2000);
		offerPageProductName = offerPage.getProductName();
		System.out.println(offerPageProductName + " is the product name on home page.");
	}

	@Then("user validated the product name grab from home page and offer page")
	public void user_validated_the_product_name_grab_from_home_page_and_offer_page() {
		Assert.assertEquals(offerPageProductName, testContextSetup.homePageProductName);
		System.out.println("Product name matched on both the pages.");
		
	}

}
