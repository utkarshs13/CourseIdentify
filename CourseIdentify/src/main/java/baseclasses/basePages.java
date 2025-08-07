package baseclasses;

import java.io.File;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageClasses.landingPage;
import utils.extendReport;

public class basePages {

	public static WebDriver driver;
	public static ExtentReports extentReports = extendReport.getReportInstance();
	public ExtentTest test;

	@FindBy(xpath = "//div[@class='css-19qryfx']//img[@alt='Coursera']")
	WebElement coursera_icon;

	/* To invoke browser Chrome or Edge */

	public void invokeBrowser(String browserName) {

		if (browserName.equalsIgnoreCase("Chrome")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-blink-features=AutomationControlled");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}

		else if (browserName.equalsIgnoreCase("Edge")) {
			EdgeOptions options = new EdgeOptions();
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		}

	}
	/* To read the property file */

	public String getPropertyFiles(String key) throws IOException {

		FileInputStream ip = new FileInputStream(System.getProperty("user.dir") + "\\resources\\config.properties");
		Properties pros = new Properties();
		pros.load(ip);
		String urlBrowser = pros.getProperty(key);
		return urlBrowser;

	}

	/* To open the webpage that readed in property file */

	public landingPage openApplication(String url) {
		test = extentReports.createTest("To Open The Website Url");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.navigate().to(url);
		reportPass("WebPage Opened SuccesFully");
		return PageFactory.initElements(driver, landingPage.class);

	}

	/* To add the pass log */

	public void reportPass(String report) {
		test.log(Status.PASS, report);
	}

	/* To add the failed log */

	public void reportFail(String report) {
		test.log(Status.FAIL, report);
	}

	/* To verify the url that opened correct */
	public void urlVerify(String expected) {
		test = extentReports.createTest("Is That Openned Correct Website");
		Assert.assertEquals(driver.getCurrentUrl(), expected);
		reportPass("The correct Url");
	}

	/* This method is used to scroll the webpage */
	public void scrollFuntion(String scrollValue) {
		JavascriptExecutor je = (JavascriptExecutor) driver;
		je.executeScript(scrollValue, "");
	}

	/* This method is used to go back to the home page */
	public void backToHomes() {
		test = extentReports.createTest("Going to Homepage");
		coursera_icon.click();
		if (coursera_icon.isEnabled()) {
			coursera_icon.click();
			reportPass("Went to homepage succesfully");
		} else {
			reportFail("Going to homepage failed");
		}

	}

	/* This method is used to take the screenshot and save to folder */
	public static void takeScreenshot(String fileName) throws IOException {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file,
				new File(System.getProperty("user.dir") + "\\screenshots\\" + fileName + "_" + timestamp + ".jpg"));
		System.out.println("\nScreen shot Succesfully Taken\n");
	}

	/* This method is used to print line in the console */
	public void line() {
		System.out.println("--------------------------------");
	}

}
