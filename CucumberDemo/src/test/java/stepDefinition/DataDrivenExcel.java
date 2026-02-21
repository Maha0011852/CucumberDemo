package stepDefinition;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import factory.BaseClassFinal;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.DataDrivenExcelPom;
import utilities.DataReader;

public class DataDrivenExcel {
	
	// WebDriver driver = BaseClassFinal.driver;
	WebDriver driver ;
	DataDrivenExcelPom dd = new DataDrivenExcelPom(BaseClassFinal.driver);

	@Given("user opens the application dd")
    public void user_opens_the_application_dd() {
		dd.clickHomeQuote();
        System.out.println("Welcome to Homepage.....");
        
    }

    @When("user enters data from Excel dd {int}")
    public void user_enters_data_from_excel_dd(int rowNum) throws IOException, InterruptedException {
    	String filePath = System.getProperty("user.dir")
    	        + "/src/test/resources/testData/Data.xlsx"; // Replace with your path
        String sheetName = "Sheet1";

        List<HashMap<String, String>> dataList = DataReader.data(filePath, sheetName);
        Map<String, String> data = dataList
        		.get(rowNum - 1);
        
        String province = data.get("province");
        String pincode = data.get("pincode");
        String suggestedAddress = data.get("suggestedAddress");

        dd.selectProvinceByIndex(province);
        dd.enterPincode(pincode);
        dd.clickSuggestedAddress(suggestedAddress);
        dd.clickYes();
        dd.clickNext();

        System.out.println("Data entered: " + province + ", " + pincode + ", " + suggestedAddress);
    }

    @Then("user should be able to navigate to Savings page after data gathering dd")
    public void user_should_be_able_to_navigate_to_savings_page_dd() {
    	System.out.println(BaseClassFinal.driver.getTitle());
    }
		
		

	}


