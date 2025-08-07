package pageClasses;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclasses.basePages;

public class forCampus extends basePages {

	WebDriver driver;
	//span[text()='Contact Us']
	@FindBy(xpath = "//*[@id=\"rendered-content\"]/div/div/main/div/div[1]/div/div[2]/div/div/div[1]/div[2]/a/span")
	 WebElement contact_Button;
	
	public forCampus(WebDriver driver) {
		this.driver=driver;
	}
	
	/* This method is used to open the registration page  */
	  public registrationPage clickCampus() throws IOException {
		  test=extentReports.createTest("Going Registration page");
		  if(contact_Button.isEnabled()) {
			  contact_Button.click();
				takeScreenshot("Screen1Message");
			  reportPass("Registration page was succesfully lauched");
		  }
		  else{
			  reportFail("Registration page was failed to load");
		  }
		  
		  return PageFactory.initElements(driver,registrationPage.class);
	  }
	
	
	
	
}
