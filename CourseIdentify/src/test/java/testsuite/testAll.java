package testsuite;

import java.io.IOException;


import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.annotations.*;

import baseclasses.basePages;
import pageClasses.forCampus;
import pageClasses.landingPage;
import pageClasses.languageFetchingPage;
import pageClasses.registrationPage;
import pageClasses.webDevelopmentPage;

public class testAll extends basePages {

	landingPage landingpage;
	webDevelopmentPage developmentPage;
	languageFetchingPage languagePage;
	forCampus campusPage;
	registrationPage registerPage;

	@BeforeTest
	public void invokeBrowser() throws IOException {
		invokeBrowser(getPropertyFiles("browser"));
	}

	@Test(priority = 1)
	public void openApplication() throws IOException {

		landingpage = openApplication(getPropertyFiles("url"));
	}

	@Test(priority = 2)
	public void VerifyUrl() {
		landingpage.verifyUrl();
	}

	@Test(priority = 3)
	public void searchData() throws IOException {
		landingpage.searchbox(getPropertyFiles("search"));
		developmentPage = landingpage.searchButton();
	}

	@Test(priority = 4)
	public void selectLevel() {
		developmentPage.SelectLevel();
	}

	@Test(priority = 5)
	public void selectLanguage() throws InterruptedException {
		developmentPage.SelectLanguage();
	}

	@Test(priority = 6)
	public void fetchingNameDurRating() {
		developmentPage.fetchingNameDurRating();
	}

	@Test(priority = 7)
	public void returnBackHomePage() {
		landingpage = developmentPage.backToHomePage();
	}

	@Test(priority = 8)
	public void HoverToLearning() {
		languagePage = landingpage.hoverToLearning();
	}

	@Test(priority = 9)
	public void displayCountLevels() throws IOException  {
		languagePage.displayAndCountLevels();
	}

	@Test(priority = 10)
	public void displayCountLanguages() {
		languagePage.displayAndCountLanguage();
	}

	@Test(priority = 11)
	public void returnBackHome() {
		landingpage = languagePage.backToHome();
	}

	@Test(priority = 12)
	public void clickForCampus() {
		campusPage = landingpage.clickForCampus();
	}

	@Test(priority = 13)
	public void clickContact() throws IOException {
		registerPage = campusPage.clickCampus();
	}

	@Test(priority = 14)
	public void FillForm() throws InvalidFormatException, IOException {
		registerPage.fillForm();
	}

	@Test(priority = 15)
	public void verifyingError() {
		registerPage.VerifyingErrorMsg();
	}

	@AfterTest
	public void close() {
		extentReports.flush();
		registerPage.close();
	}

}
