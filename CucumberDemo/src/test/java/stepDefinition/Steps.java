
package stepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AboutYourOwnPage;
import pageObjects.HomePage;
import pageObjects.SavingsPage;
import org.testng.Assert;
import factory.BaseClassFinal;

public class Steps {

	 WebDriver driver = BaseClassFinal.driver;
	 HomePage hp = new HomePage(BaseClassFinal.driver);
	 
	 private Scenario scenario;

	 @Before
	 public void beforeScenario(Scenario scenario) {
	     this.scenario = scenario;
	 }

	    @Given("user opens the application")
	    public void user_opens_the_application() {
	    	
	    	hp.clickHomeQuote();
	        System.out.println("Welcome to Homepage.....");
	    }
	    
	    @When("user gathers province {string}")
	    public void user_gathers_province(String province) throws InterruptedException {
	    	hp.selectProvinceByIndex(province);	
	        
	    }
	    
	    @When("user enters pincode {string}")
	    public void user_enters_pincode(String pincode) {

	        //HomePage hp = new HomePage(BaseClassFinal.driver);
	        hp.enterPincode(pincode);
	    }

	    @When("user clicks suggested address {string}")
	    public void user_clicks_suggested_address(String addressValue) throws InterruptedException {
	        
	    	hp.clickSuggestedAddress(addressValue);
	    	Thread.sleep(5000);
	    	hp.clickYes();
	    	Thread.sleep(5000);
	    	hp.clickNext();
	    	Thread.sleep(5000);    
	    }	
	    
	    @When("user selects coverage start date with month {string} and day {string}") 
	    public void user_selects_coverage_start_date_with_month_and_day(String monthIndex, String dayIndex) { 
	    	hp.selectCoverageStartDate(monthIndex, dayIndex);	    	
	    	}

	    @When("user gathers Year Home Built {string}")
	    public void user_gathers_year_home_built(String year) throws InterruptedException {
	    	hp.enterYearHomeBuilt(year);
	       
	    }
	   

	    @When("user gathers basement")
	    public void user_gathers_basement() {
	      hp.selectBasementNo();
	    }
	    
	   

	    @When("user gathers roof replacement year {string} and material {string}")
	    public void user_gathers_roof_replacement_year_and_material(String year, String material) {
	    	hp.roofReplacement(year, material);
	        
	    }
	  
	    @When("user gathers Home Based Business")
	    public void user_gathers_home_based_business() {
	      hp.selectHomeBasedBusinessNo();
	    }
	    

	    @When("user gathers High-value Items bikevalue {string}")
	    public void user_gathers_high_value_items_bikevalue(String bikevalue) {
	        hp.addHighValueItem(bikevalue);
	    }
	    
	    @And("user performs validation")
	    public void user_performs_validation() {

	        if (scenario.getSourceTagNames().contains("@skipValidation")) {
	            System.out.println("Skipping validation step...");
	            return;
	        }

	        System.out.println("Validation executed...");
	        hp.performValidation();   // Call your page method if needed
	    }
	    
	    
	    /*
	    @When("user gathers data for all the pages under Your Home page {string}")
	    public void user_gathers_data_for_all_the_pages_under_your_home_page(String value) throws InterruptedException {
	        //HomePage hp = new HomePage(BaseClassFinal.driver);
	        //hp.clickHomeQuote();
	        //hp.selectProvinceByIndex(province);	         
	        //Thread.sleep(5000);
	        //hp.enterPropertyAddress("N6G0T8");
	        //hp.clickSuggestedAddress(value);
	        //hp.clickYes();
	        //hp.clickNext();
	        //hp.selectCoverageStartDate(1, 3);
	      	//hp.enterYearHomeBuilt("2017");
	      	//hp.selectBasementNo();
	      	//hp.roofReplacement("2022", 4);
	      	//hp.selectHomeBasedBusinessNo();
	      	//hp.addHighValueItem("3000");
	        
	        System.out.println("Home Page - Completed");
	    } */

	    @When("user should be able to navigate to Savings page after data gathering")
	    public void user_should_be_able_to_navigate_to_savings_page_after_data_gathering() {
	        System.out.println(BaseClassFinal.driver.getTitle());
	    }
}
	    

 

   /* @When("user gathers data for all the pages under Savings Page")
    public void user_gathers_data_for_all_the_pages_under_savings_page() throws InterruptedException {
        System.out.println("Gathering data for all pages under Savings page...");
      	 
        SavingsPage sp = new SavingsPage(driver);
      	 sp.selectWaterProtectionSystem();
      	 sp.addClaim("Windstorm & Hail", 2, 2);
      	 sp.additionalSavingsNo();
      	 sp.groupInformationNotApplicable();
    }

    @Then("user should be able to navigate to About You page after data gathering")
    public void user_should_be_able_to_navigate_to_about_you_page_after_data_gathering() {
        System.out.println("Validating navigation to About You page...");
        WebElement sectionName = driver.findElement(By.linkText("About You"));
        String actual2 = sectionName.getText();
        System.out.println(actual2);
    }
}
    
    /*
    
    @When("user gathers data for all the pages under About You  Page")
    public void user_gathers_data_for_all_the_pages_under_about_you_page() throws InterruptedException {
    	
    AboutYourOwnPage ap = new AboutYourOwnPage(driver);
    	
   	 ap.enterName("Krish", "Anju");
   	 ap.selectDateOfBirth("1995", "Jun", "15");
   	 ap.selectPersonalDetails();
   	 ap.enterContactInfo("7059882845", "maha.veerakumark@gmail.com");
   	 Thread.sleep(7000);
   	 ap.clickBuyOnline();
    } */



   /* @When("user gathers data for all the pages")
    public void user_gathers_data_for_all_the_pages() {
        System.out.println("Gathering data for all pages...");
        // HomePage home = new HomePage(driver);
        // home.collectAllPagesData();
    }

    @Then("user should be able to download the quote")
    public void user_should_be_able_to_download_the_quote() {
        System.out.println("Downloading the quote...");
        // QuotePage quote = new QuotePage(driver);
        // quote.downloadQuote();
    }

    @Then("user should be able to see the quote generated after data gathering")
    public void user_should_be_able_to_see_the_quote_generated_after_data_gathering() {
        System.out.println("Validating quote generation...");
        // QuotePage quote = new QuotePage(driver);
        // quote.verifyQuoteGenerated();
    }
    */
	    



