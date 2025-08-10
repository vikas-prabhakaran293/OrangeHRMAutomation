package orangeHRMTestCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import baseClassOrangeHRM.BaseClass;
import locators.loginpageLocatorsOrangeHRM;

public class loginPageTestCase extends BaseClass {
	public loginpageLocatorsOrangeHRM loginPageLocators;
	public WebDriverWait wait;
	
	@BeforeClass
	public void launchBrowser() {
		browserLaunch();
		loginPageLocators = new loginpageLocatorsOrangeHRM();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@Test(priority = 1)
	public void checkTheLoginPage() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
		String actualResult = driver.getCurrentUrl();
		String expectedResult = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("Opened the login page in the browser");
	}

	@Test(priority = 2)
	public void checkBrandingImage() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.brandingImage)));
		Assert.assertTrue((loginPageLocators.brandingImage).isDisplayed());
		System.out.println("Branding image is displayed in the Web Page");
	}

	@Test(priority = 3)
	public void loginPageLogo() {
		Assert.assertTrue((loginPageLocators.LoginPageLogo).isDisplayed());
		System.out.println("Login Page Logo is displayed in the Web Page");
	}

	@Test(priority = 4)
	public void loginPageTitle() {
		Assert.assertTrue((loginPageLocators.LoginPageTitle).isDisplayed());
		System.out.println("The page title was: " + (loginPageLocators.LoginPageTitle).getText());
	}

	@Test(priority = 5)
	public void forgotPasswordDisplayed() {
		Assert.assertTrue((loginPageLocators.ForgotPwd).isDisplayed());
		System.out.println((loginPageLocators.ForgotPwd).getText());
	}

	@Test(priority = 6)
	public void verifyTheRequiredfieldvalidation() {
		loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.UnRequiredFieldAlert)));
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.PwdRequiredFieldAlert)));
		Assert.assertTrue((loginPageLocators.UnRequiredFieldAlert).isDisplayed());
		Assert.assertTrue((loginPageLocators.PwdRequiredFieldAlert).isDisplayed());
		System.out
		.println("Alert message for the Username Field: " + (loginPageLocators.UnRequiredFieldAlert).getText());
		System.out.println(
				"Alert message for the Password Field: " + (loginPageLocators.PwdRequiredFieldAlert).getText());
		driver.navigate().refresh();
	}

	@Test(priority = 7)
	public void verifyTheUsernamefieldvalidationoid() {
		loginPageLocators.EnterUserName("");
		loginPageLocators.EnterPwd("admin123");
		loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.UnRequiredFieldAlert)));
		Assert.assertTrue((loginPageLocators.UnRequiredFieldAlert).isDisplayed());
		System.out.println("Verification for the Username validation");
		System.out
		.println("Alert message for the Username Field: " + (loginPageLocators.UnRequiredFieldAlert).getText());
		driver.navigate().refresh();
	}

	@Test(priority = 8)
	public void verifyThePasswordfieldvalidationoid() {
		loginPageLocators.EnterUserName("admin");
		loginPageLocators.EnterPwd("");
		loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.PwdRequiredFieldAlert)));
		Assert.assertTrue((loginPageLocators.PwdRequiredFieldAlert).isDisplayed());
		System.out.println("Verification for the Password validation");
		System.out.println(
				"Alert message for the Password Field: " + (loginPageLocators.PwdRequiredFieldAlert).getText());
		driver.navigate().refresh();
	}


	@Test (priority = 9) public void loginwithInvalidUsername () {
		loginPageLocators.EnterUserName("admin Test");
		loginPageLocators.EnterPwd("admin123");
		loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.inValidAlertMessage)));
		Assert.assertTrue((loginPageLocators.inValidAlertMessage).isDisplayed());
		System.out.println("Alert message for the invalid Username: "+(loginPageLocators.inValidAlertMessage).getText());
		loginPageLocators.clearFields(); }

	@Test (priority = 10) public void loginwithInvalidPassword () {
		loginPageLocators.EnterUserName("admin");
		loginPageLocators.EnterPwd("Admin1234"); loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.
				inValidAlertMessage)));
		Assert.assertTrue((loginPageLocators.inValidAlertMessage).isDisplayed());
		System.out.println("Alert message for the invalid Password: "+(
				loginPageLocators.inValidAlertMessage).getText());
		loginPageLocators.clearFields(); }

	@Test (priority = 11) public void loginwithInvalidUNandPWD () {
		loginPageLocators.EnterUserName("adminTest");
		loginPageLocators.EnterPwd("Admin1234"); loginPageLocators.ClickLoginBtn();
		wait.until(ExpectedConditions.visibilityOf((loginPageLocators.
				inValidAlertMessage)));
		Assert.assertTrue((loginPageLocators.inValidAlertMessage).isDisplayed());
		System.out.println("Alert message for the invalid Credentials: "+(
				loginPageLocators.inValidAlertMessage).getText());
		loginPageLocators.clearFields(); }
	
	@Test(priority = 12)
	public void verifyForgotPwd() {
		loginPageLocators.clickForgotPwd();
		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/auth/requestPasswordResetCode"));
		String actualResult = driver.getCurrentUrl();
		String expectedResult = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/requestPasswordResetCode";
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("Redirected to the reset password page successfully!");
		loginPageLocators.clickCancelBtnofForgotPwd();
		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
		String actualResult1 = driver.getCurrentUrl();
		String expectedResult1 = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		Assert.assertEquals(actualResult1, expectedResult1);
		System.out.println("Redirected to the login page successfully!");
	}

	@Test(priority = 13)
	public void verifyValidCredentials() {
		loginPageLocators.EnterUserName("admin");
		loginPageLocators.EnterPwd("admin123");
		loginPageLocators.ClickLoginBtn();
		wait.until(
				ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index"));
		String actualResult = driver.getCurrentUrl();
		String expectedResult = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("Logged in successfully and redirected to the Dashboard");
	}
}
