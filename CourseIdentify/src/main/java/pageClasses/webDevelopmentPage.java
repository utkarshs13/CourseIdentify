package pageClasses;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseclasses.basePages;

public class webDevelopmentPage extends basePages {

	WebDriver driver;
	
	@FindBy(xpath = "//div[@data-testid='Beginner-false']//input[@type='checkbox']")
	WebElement beginner_box;
	
//	@FindBy(xpath = "//button[@aria-label='Show more Language options']/span")
	@FindBy(xpath = "//*[@id='cds-react-aria-17']")
	WebElement language_box;
	
	@FindBy(xpath ="//div[@aria-label='Select Language options']//div[@data-testid='English-false']//label//span//span//input[@type='checkbox']")
	WebElement language_english;
	
	@FindBy(xpath ="//span[normalize-space()='Apply']")
	WebElement language_apply;
	
	@FindBy(xpath = "//h3[contains(@class,'cds-CommonCard-title')]")
	List<WebElement> course_Name;
	
	@FindBy(xpath = "//div[@data-e2e='ProductCard']//h2")
	List<WebElement> course_Name2;
	
	@FindBy(xpath = "//div[contains(@class,'cds-CommonCard-metadata')]/p")
	List<WebElement> learning_Hours;
	
	@FindBy(xpath = "//p[contains (text(),'Months')]")
	List<WebElement> learning_Hours2;
	
	@FindBy(xpath = "//div[contains(@class,'cds-CommonCard-ratings')]//p[1]")
	List<WebElement>  course_rating;
	
	@FindBy(xpath = "//div[contains(@class,'product-reviews')]/p[1]")
	List<WebElement>  course_rating2;
	

	
	public webDevelopmentPage(WebDriver driver) {
		this.driver=driver;
	}
	
	/* This method is used to select the beginner in filter box  */
	public void SelectLevel() {
		test=extentReports.createTest("Is level clicked or not");
		scrollFuntion("window.scrollBy(0,550)");
		
		if(beginner_box.isEnabled()) {
			beginner_box.click();
			reportPass("Selecting level are succesfully completed");
		}
		else {
			reportFail("Selecting level are failed");
		}
		
	}
	
	/* This method is used to select english in  filter box*/
	public void SelectLanguage() throws InterruptedException {
		test=extentReports.createTest("Is language clicked or not");
		scrollFuntion("window.scrollBy(0,1200)");
		language_box.click();
		Thread.sleep(1000);
		
		if(language_english.isEnabled()) {
			language_english.click();
			language_apply.click();
			reportPass("Selecting language are succesfully completed");
		}
		else {
			reportFail("Selecting language are failed");
		}
		scrollFuntion("window.scrollBy(0,-1150)");
		
	}
	
	/* This method is used to displaying the Course Name,Duration and Rating */
	public void fetchingNameDurRating() {
		
		test=extentReports.createTest("Is course name,rating and duration fetching are done");
		
		int courseNameSize=course_Name.size();
		int courseName2Size=course_Name2.size();
		int learning_HoursSize=learning_Hours.size();
		int learning_Hours2Size=learning_Hours2.size();
		int course_ratingSize=course_Name.size();
		int course_rating2Size=course_rating2.size();
		
		
		if(courseNameSize!=0)
		{
			String[] course_NameArray=new String[courseNameSize];
			
			     System.out.println("Course Names are :");
			     line();
			     for(int i=0;i<2;i++) {
			    	 course_NameArray[i]=course_Name.get(i).getText();
			    	 System.out.println(course_NameArray[i]);
			    	 
			    	 System.out.println("");
			     }   
			
			
		}
		else { 
			String[] course_NameArray=new String[courseName2Size];
			
		     System.out.println("First Two Course Names are :");
		     line();
		     for(int i=0;i<2;i++) {
		    	 course_NameArray[i]=course_Name2.get(i).getText();
		    	 System.out.println(course_NameArray[i]);
		    	 System.out.println("");
		     }
			
	}
		if(learning_HoursSize!=0)
		{
			String[] learning_HoursArray=new String[learning_HoursSize];
		     System.out.println("First Two Course Duration are :");
		     line();
		     for(int i=0;i<2;i++) {
		    	 learning_HoursArray[i]=learning_Hours.get(i).getText();
		    	 String[] a=learning_HoursArray[i].split("·");
		    	 System.out.println(a[2]);
		    	 System.out.println("");
		     }
		}
		else {
			String[] learning_HoursArray=new String[learning_Hours2Size];
			 System.out.println("First Two Course Duration are :");
		     line();
		     for(int i=0;i<2;i++) {
		    	 learning_HoursArray[i]=learning_Hours2.get(i).getText();
		    	 String[] a=learning_HoursArray[i].split("·");
		    	 System.out.println(a[2]);
		    	 System.out.println("");
		     }
		}
		if(course_ratingSize!=0) {
			String[] course_ratingArray=new String[course_ratingSize];
			 System.out.println("First Two Course Rating are :");
		     line();
		     for(int i=0;i<2;i++) {
		    	 course_ratingArray[i]=course_rating.get(i).getText();
		    	 System.out.println(course_ratingArray[i]);
		    	 System.out.println("");
		     }
		}
		else{
			String[] course_ratingArray=new String[course_rating2Size];
			 System.out.println("First Two Course Rating are :");
		     line();
		     for(int i=0;i<2;i++) {
		    	 course_ratingArray[i]=course_rating2.get(i).getText();
		    	 System.out.println(course_ratingArray[i]);
		    	 System.out.println("");
		     }
		}
		
		reportPass("All are fetched Succesfully");
	

	}
	/* This method is used to go homepage  */
	public landingPage backToHomePage()  {
		
		backToHomes();
		
		
		return PageFactory.initElements(driver, landingPage.class);
	}
	
	
}
