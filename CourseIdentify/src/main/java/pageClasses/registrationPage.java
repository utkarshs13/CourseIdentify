package pageClasses;

import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseclasses.basePages;
import utils.readExcel;

public class registrationPage extends basePages {

	WebDriver driver;
	String[] values = new String[11];

	@FindBy(id = "FirstName")
	WebElement firstname;

	@FindBy(id = "LastName")
	WebElement lastname;

	@FindBy(id = "Title")
	WebElement job_title;

	@FindBy(id = "Primary_Discipline__c")
	WebElement course;

	@FindBy(id = "Email")
	WebElement email;

	@FindBy(id = "Phone")
	WebElement phone;

	@FindBy(id = "Company")
	WebElement company;

	@FindBy(id = "Institution_Type__c")
	WebElement institution_type;

	@FindBy(id = "Country")
	WebElement country;

	@FindBy(id = "State")
	WebElement state;

	@FindBy(id = "What_the_lead_asked_for_on_the_website__c")
	WebElement description;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit_button;

	@FindBy(id = "ValidMsgEmail")
	WebElement error_msg;

	public registrationPage(WebDriver driver) {

		this.driver = driver;
	}

	// This method is used to read the values from excel and save to an array 
	public void fillForm() throws InvalidFormatException, IOException {
		test = extentReports.createTest("Filling the registration Form");
		/*
		for (int i = 0; i < values.length; i++) {
			values[i] = readExcel.readExcelfile(1, i);
//			System.out.println("The Values are:"+values[i]);
		}
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOf(firstname));
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("WebPage Loading Error");
			reportFail("Error In coursera Page(Its not Showing the form)");
		}
*/
		/* In this sending values to input filed 
		firstname.sendKeys(values[0]);
		lastname.sendKeys(values[1]);
		job_title.sendKeys(values[2]);
		Select se = new Select(course);
		se.selectByVisibleText(values[3]);
		email.sendKeys(values[4]);
		phone.sendKeys(values[5]);
		company.sendKeys(values[6]);
		Select ses = new Select(institution_type);
		ses.selectByVisibleText(values[7]);
		Select sess = new Select(country);
		sess.selectByVisibleText(values[8]);
		Select s = new Select(state);
		s.selectByVisibleText(values[9]);
		Select sm = new Select(description);
		sm.selectByVisibleText(values[10]);*/
		
		firstname.sendKeys("Akaksha");
		lastname.sendKeys("Arolkar");
		reportPass("Filling the registration form was succesfully completed");
		submit_button.click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		takeScreenshot("ErrorMessage");

	}

	/* This method is used to verifying the Error message */
	public void VerifyingErrorMsg() {
		test = extentReports.createTest("Verifying The error Message");
		String Expected = "Must be valid email.";
		String Actual = error_msg.getText().substring(0, 20);

		if (Expected.equals(Actual)) {

			reportPass("Expected and Actual Error Msg Are Same");
			System.out.println("Expected and Actual Error Msg Are Same :" + Actual);
			line();
		} else {

			reportFail("Expected and Actual Error Msg Are Not Same");
			System.out.println("Expected and Actual Error Msg Are Not Same :" + Actual);
			line();
		}
	}

	/* This method is used to close the browser */
	public void close() {
		driver.quit();

	}

}
