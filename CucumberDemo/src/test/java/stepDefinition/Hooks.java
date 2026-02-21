package stepDefinition;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import factory.BaseClassFinal;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	 WebDriverWait wait;
	 WebDriver driver;
	 Properties p;
     

	  /*  @Before
	    public void setup() {
	    	BaseClassFinal.driver = new ChromeDriver();
	    	BaseClassFinal.driver.manage().window().maximize();

	        wait = new WebDriverWait(BaseClassFinal.driver, Duration.ofSeconds(10));
	        BaseClassFinal.driver.get(
	            "https://www.tdinsurance.com/products-services/home-insurance/coverage/ontario"
	        );

	        try {
	            WebElement acceptCookies = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                    By.xpath("//button[contains(., 'Accept all')]")
	                )
	            );
	            acceptCookies.click();
	        } catch (Exception e) {
	            System.out.println("No cookie banner found.");
	        }
	    } */
	    
	    
	    	@Before
	    	public void setup1() throws IOException {

	    	    // Initialize driver from BaseClassFinal
	    	    driver = BaseClassFinal.initilizeBrowser();

	    	    // Initialize WebDriverWait BEFORE interacting with the page
	    	    wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    	    // Load config
	    	    p = BaseClassFinal.getProperties();

	    	    // Maximize window
	    	    driver.manage().window().maximize();

	    	    // Navigate to application URL
	    	    driver.get(p.getProperty("appURL"));

	    	    // Handle cookie banner if present
	    	    try {
	    	        WebElement acceptCookies = wait.until(
	    	            ExpectedConditions.elementToBeClickable(
	    	                By.xpath("//button[contains(., 'Accept all')]")
	    	            )
	    	        );
	    	        acceptCookies.click();
	    	        wait.until(ExpectedConditions.invisibilityOf(acceptCookies));
	    	        System.out.println("Cookies banner dismissed.");
	    	    } catch (Exception e) {
	    	        System.out.println("No cookie banner found, skipping...");
	    	    }
	    	}

	    			
		
			

	    @After
	    public void tearDown() {
	    	BaseClassFinal.driver.quit();
	    }

}
