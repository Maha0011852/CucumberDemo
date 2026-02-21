package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.BaseClassFinal;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.SavingsPage;

public class SavingsPageSteps {
	
	 WebDriver driver = BaseClassFinal.driver;
	 WebDriverWait wait;
	 
	 SavingsPage sp = new SavingsPage(BaseClassFinal.driver);
	

	    @And("the user gathers data for monitered systems")
	    public void the_user_gathers_data_for_monitored_systems() {
	    	sp.selectWaterProtectionSystem();
	    }

	    @And("user gathers data for claims history claimname {string} and Year {string} and Month {string}")
	    public void user_gathers_claims_history(String claimName, String year, String month) {
	    	sp.addClaim(claimName, year, month);
	    	//System.out.println("Adding claim: "+ claimName + " " + year + " " + month);
	       
	    }

	    @And("user gathers data for additional savings")
	    public void user_gathers_data_for_additional_savings() {
	    	sp.additionalSavingsNo();
	        
	    }

	    @And("user gathers group information")
	    public void user_gathers_group_information() {
	    	sp.groupInformationNotApplicable();
	        
	    }
	

	@Then("user should be able to navigate to About You page after data gathering")
	public void user_should_be_able_to_navigate_to_about_you_page_after_data_gathering() {
		System.out.println("Validating navigation to About Your Own page...");
        String title = driver.getTitle();
        System.out.println(title);
        
        /*	System.out.println("Gathering data for all pages under Your Savings page...");
       	SavingsPage sp = new SavingsPage(driver);
       	sp.selectWaterProtectionSystem();
       	sp.addClaim("Windstorm & Hail", 2, 2);
       	sp.additionalSavingsNo();
       	sp.groupInformationNotApplicable();
       	
       	System.out.println("Savings - Completed"); */
     
	
	} 

}
