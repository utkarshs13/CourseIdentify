package pageClasses;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclasses.basePages;

public class languageFetchingPage extends basePages{

	
	WebDriver driver;
	@FindBy(xpath = "/html/body/div[2]/div/div/div[1]/main/div[2]/div/div/div/div/div[1]/div/div[4]//div[@class='cds-checkboxAndRadio-labelText']/span")
    List<WebElement> Levels;
	
	@FindBy(xpath = "//button[@aria-label='Show more Language options']/span")
	WebElement language_box;
	
	@FindBy(xpath = "//div[@aria-label='Select Language options']//div[@class='cds-checkboxAndRadio-labelText']/span")
	List<WebElement> Languages;
	
	@FindBy(xpath = "//div[@role='dialog']//div//span[contains(text(),'Close')]")
	WebElement close_Languages;
	
	public languageFetchingPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	/* This method is used to go display count and names of levels  */
	public void displayAndCountLevels() throws IOException {
		test=extentReports.createTest("Displaying count and levels name");
		line();
		
		
		//By langsall=By.xpath("/html/body/div[2]/div/div/div[1]/main/div[2]/div/div/div/div/div[1]/div/div[4]/div/div/div/label");
		By langsall=By.xpath("/html/body/div[2]/div/div/main/div[2]/div/div/div/div/div[1]/div/div[8]/div[1]/div[1]/div[1]/div/label");
		List<WebElement> Levels = driver.findElements(langsall);
		
		System.out.println("\nThe total number of Levels = "+Levels.size());		
		System.out.println("");
		System.out.println("The levels are: ");

		for (int i = 0; i < Levels.size(); ++i) {

			System.out.println(Levels.get(i).getText());
		}
		
			if(Levels.size()!=0) {
				reportPass("Displaying count and levels name are done");
			}
			else {
				reportFail("Displaying count and levels name are failed");
			}
			takeScreenshot("ErrorMessage");
		}
	
	
	
	/* This method is used to go display count and names of languages  */
	public void displayAndCountLanguage() {
		test=extentReports.createTest("Displaying count and languages");
		language_box.click();
		line();
		System.out.println("Total Count in Languages :"+Languages.size());
		for(int i=0;i<Languages.size();i++) {
			System.out.println(Languages.get(i).getText());
			if(Languages.size()!=0) {
				reportPass("Displaying count and languages name are done");
			}
			else {
				reportFail("Displaying count and languages name are failed");
			}
		}
		
		
		close_Languages.click();
	}
	
	/* This method is used to go homepage  */
	public landingPage backToHome() {
		
		backToHomes();
		return PageFactory.initElements(driver, landingPage.class);
	}
	
	
	
	
	
	
	
}
