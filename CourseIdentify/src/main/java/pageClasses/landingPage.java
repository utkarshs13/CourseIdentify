package pageClasses;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseclasses.basePages;

public class landingPage extends basePages{
	
	
	WebDriver driver;
	
	@FindBy(xpath = "//input[@placeholder='What do you want to learn?']")
	public WebElement search_box;
	
	@FindBy(xpath = "//button[@class='nostyle search-button']//div[@class='magnifier-wrapper']")
	public WebElement search_button;
	
	@FindBy(xpath = "//span[normalize-space()='Explore']")
	public WebElement explore_Icon;
	
	@FindBy(xpath = "//span[normalize-space()='Language Learning']")
	public WebElement learning_hover;
	
	@FindBy(xpath = "//a[@data-click-value='{\"hideAnchorColor\":true,\"href\":\"/search?topic=Language%20Learning&index=prod_all_launched_products_term_optimization&query=free\",\"name\":\"Free courses\",\"namespace\":{\"action\":\"click\",\"app\":\"front_page\",\"component\":\"megamenu_item\",\"page\":\"front_page_story\"},\"schema_type\":\"FRONTEND\",\"sectionName\":\"Get started\",\"tabName\":\"Language Learning\",\"type\":\"simple_menu_item\",\"url\":\"/search?topic=Language%20Learning&index=prod_all_launched_products_term_optimization&query=free\"}']")
	public WebElement click_On;
	
	@FindBy(xpath = "//a[text()='For Campus']")
	public WebElement click_For_Campus;
	
	
	
	
	public landingPage(WebDriver driver) {
		this.driver =driver;
	}

     
	public void verifyUrl() {
		   
		   urlVerify("https://www.coursera.org/");
	}
	
	/* This method is used send values to search box  */
	public void searchbox(String values) {
		test=extentReports.createTest("Is That searchBox visible");
		WebDriverWait wait=new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(search_box));
		if(search_box.isEnabled()) {
		search_box.sendKeys(values);
		reportPass("Search box is visble");
		}
		else {
			reportFail("Search box is not visble");
		}
		
	}
	
	/* This method is used to click on search box*/
	public webDevelopmentPage searchButton() {
		search_button.click();
		
		return PageFactory.initElements(driver,webDevelopmentPage.class);
	}
	
	/* This method is used to go learning language page and click on free courses  */
	public  languageFetchingPage hoverToLearning() {
		Actions action=new Actions(driver);
		action.moveToElement(explore_Icon).build().perform();
		action.moveToElement(learning_hover).build().perform();
		click_On.click();
		return PageFactory.initElements(driver, languageFetchingPage.class);
		
	}
	
	
	/* This method is used to go for campus page  */
	public forCampus clickForCampus() {
		test=extentReports.createTest("Going For Campus coursera page");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			 if(click_For_Campus.isEnabled()) {
				 click_For_Campus.click();
				  reportPass("For Campus coursera page was succesfully lauched");
			  }
			  else{
				  reportFail("For Campus coursera page was failed to load");
			  }
			
			return PageFactory.initElements(driver,forCampus.class);

	}
	
}
