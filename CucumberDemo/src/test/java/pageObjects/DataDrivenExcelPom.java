package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class DataDrivenExcelPom extends BasePage{

		public DataDrivenExcelPom(WebDriver driver) {
			super(driver);
		
		}
		
		//Locators
		//Your Home page - Page 1
		
		@FindBy(linkText = "Home Quote")
		    WebElement homeQuoteLink;
		
		@FindBy(xpath = "//select[@id='quoterEngine.question.province']")
		    WebElement provinceDropdown;
		
		 @FindBy(xpath = "//input[@id='quoterEngine.question.propertyAddress']")
		    WebElement propertyAddress;
		 
		   @FindBy(xpath = "//button[@aria-label='Yes']")
		    WebElement yesButton;

		    @FindBy(id = "quoterEngine.footerButton.next")
		    WebElement nextButton1;
		    
		
		// Action Methods
	   /* public void clickHomeQuote () {
			
	    	//homeQuoteLink.click();
	    	wait.until(ExpectedConditions.elementToBeClickable(homeQuoteLink)).click();
		} */
	    
	    public void clickHomeQuote() { wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Home Quote") )).click(); }
	    
	    public void selectProvinceByIndex(String province) throws InterruptedException {
	    	wait.until(ExpectedConditions.elementToBeClickable(provinceDropdown));
	        Select select = new Select(provinceDropdown);
	        select.selectByVisibleText(province);
	        Thread.sleep(5000);
	    }
	       
	    
	    
	    public void enterPincode(String pincode) {
	    	
	    	wait.until(ExpectedConditions.visibilityOf(propertyAddress));
	        propertyAddress.sendKeys(pincode);
	        
	    }
	    public void clickSuggestedAddress(String addressValue) {
	        
	    	//wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionLocator));
	    	
	       // wait.until(ExpectedConditions.elementToBeClickable((By.xpath("//span[text()='"+addressValue+"']")))).click();
	    	WebElement suggestion = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//*[contains(text(),'" + addressValue + "')]") ) ); 
	    	suggestion.click();
	    	
	    }
	    public void clickYes() {
	    	wait.until(ExpectedConditions.elementToBeClickable(yesButton));
	        yesButton.click();
	    }

	    public void clickNext() {
	    	wait.until(ExpectedConditions.elementToBeClickable(nextButton1));
	        nextButton1.click();
	    }
	    
}
