package stepDefinition;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.BaseClassFinal;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AboutYourOwnPage;
import pageObjects.HomePage;
import pageObjects.SavingsPage;

public class AboutYourOwnPageSteps {
	
	 WebDriver driver = BaseClassFinal.driver;
	 WebDriverWait wait;
	

	@When("user gathers data for all the pages under About You  Page")
	public void user_gathers_data_for_all_the_pages_under_about_you_page(DataTable dataTable) throws InterruptedException {
	     
	   	Map<String, String> dataMap = dataTable.asMap(String.class,String.class);

	   	
	   	String firstName = dataMap.get("firstName");
	    String lastName  = dataMap.get("lastName");
	    String year      = dataMap.get("year");
	    String month     = dataMap.get("month");
	    String day       = dataMap.get("day");
	    String phone     = dataMap.get("phone");
	    String email     = dataMap.get("email");

	    AboutYourOwnPage ayo = new AboutYourOwnPage(driver);

	    ayo.enterName(firstName, lastName);
	    ayo.selectDateOfBirth(year, month, day);
	    ayo.selectPersonalDetails();
	    ayo.enterContactInfo(phone, email);
	   
	   	
	   	System.out.println("AboutYourOwnPage- Completed"); 
	}

	@Then("user should be able to see the quote generated after data gathering")
	public void user_should_be_able_to_see_the_quote_generated_after_data_gathering() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Validating navigation to final page...");
        String title = driver.getTitle();
        System.out.println(title);
   
	}

}
