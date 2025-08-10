package orangeHRMTestCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseClassOrangeHRM.BaseClass;
import locators.PIMLocators;
import locators.loginpageLocatorsOrangeHRM;

public class EmployeesCRUDfunctionalites extends BaseClass{
	public loginpageLocatorsOrangeHRM loginPageLocators;
	public PIMLocators pimLocators;
	public WebDriverWait wait;

	
	 @BeforeClass
	 public void launchBrowser() {
		 loginPageLocators = new loginpageLocatorsOrangeHRM(); 
		 pimLocators = new PIMLocators(); 
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10)); }
	 
	@Test(priority = 1)
	public void OpenPIM() {
		wait.until(ExpectedConditions.elementToBeClickable((pimLocators.PIMinMenu)));
		pimLocators.clickPIMinMenu();
		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList"));
		String actualResult = driver.getCurrentUrl();
		String expectedResult = "https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList";
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("Opened the PIM page successfully");
	}
	@Test(priority = 2)
	public void OpenAddEmployee() {
		pimLocators.clickAddEmployee();
		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/pim/addEmployee"));
		String actualResult = driver.getCurrentUrl();
		String expectedResult = "https://opensource-demo.orangehrmlive.com/web/index.php/pim/addEmployee";
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("Opened the Add Employee page successfully");
	}
	@Test(priority = 3)
	public void AddEmployees() {
		pimLocators.EnterFirstName("Test");
		pimLocators.EnterLastName("User 2");
		pimLocators.createCredentialsToggle();
		pimLocators.EnterUsername("Test2");
		pimLocators.EntePassword("Test123");
		pimLocators.EnteConfirmPassword("Test123");
		pimLocators.ClickSaveBtn();
		wait.until(ExpectedConditions.visibilityOf((pimLocators.ConfirmationMsg)));
		Assert.assertTrue((pimLocators.ConfirmationMsg).isDisplayed());
		System.out.println("The confirmation message for the 1st employee addition was: "+(pimLocators.ConfirmationMsg).getText());
		pimLocators.EnterDOB("2000-03-07");
		pimLocators.ClickGenderMale();
		pimLocators.ClickDetailsPageSaveBtn();
		pimLocators.clickEmployeeList();
		pimLocators.clickAddEmployee();
		pimLocators.EnterFirstName("Test");
		pimLocators.EnterLastName("User 3");
		pimLocators.createCredentialsToggle();
		pimLocators.EnterUsername("Test3");
		pimLocators.EntePassword("Test123");
		pimLocators.EnteConfirmPassword("Test123");
		pimLocators.ClickSaveBtn();
		wait.until(ExpectedConditions.visibilityOf((pimLocators.ConfirmationMsg)));
		Assert.assertTrue((pimLocators.ConfirmationMsg).isDisplayed());
		System.out.println("The confirmation message for the 2nd employee addition was: "+(pimLocators.ConfirmationMsg).getText());
		pimLocators.clickAddEmployee();
		pimLocators.EnterFirstName("Test");
		pimLocators.EnterLastName("User 4");
		pimLocators.createCredentialsToggle();
		pimLocators.EnterUsername("Test4");
		pimLocators.EntePassword("Test123");
		pimLocators.EnteConfirmPassword("Test123");
		pimLocators.ClickSaveBtn();
		wait.until(ExpectedConditions.visibilityOf((pimLocators.ConfirmationMsg)));
		Assert.assertTrue((pimLocators.ConfirmationMsg).isDisplayed());
		System.out.println("The confirmation message for the 3rd employee addition was: "+(pimLocators.ConfirmationMsg).getText());
		pimLocators.clickEmployeeList();
	}
	@Test(priority = 4)
	public void SearchtheAddedRecords() {
		pimLocators.EnterEmployeeName("Test User");
		pimLocators.ClickSearchBtn();
		wait.until(ExpectedConditions.visibilityOf((pimLocators.NoOfRecords)));
		Assert.assertTrue((pimLocators.NoOfRecords).isDisplayed());
		System.out.println("The number of newly created records was: "+(pimLocators.NoOfRecords).getText());
		wait.until(ExpectedConditions.visibilityOf((pimLocators.SearchedRecords)));
		Assert.assertTrue((pimLocators.SearchedRecords).isDisplayed());
		System.out.println("Names Verified");
		System.out.println("The Newly added records Details!!!");
		System.out.println("------------------------------------");
		System.out.println((pimLocators.SearchedRecords).getText());
	}
	@Test(priority = 5)
	public void Logout() {
		LogoutApp();
		System.out.println("Logged out from the OrangeHRM Succesfully");
	}
	@AfterClass
	public void closeBrowser() {
		closeApp();
	}
}
