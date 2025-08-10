package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClassOrangeHRM.BaseClass;

public class loginpageLocatorsOrangeHRM extends BaseClass {
	public WebDriverWait wait;
	String Username = "admin";
	String Password = "admin123";
	String InvalidUsername = "Demo";
	String InvalidPassword = "Testing@123";
	String givenAlertMessage = "Invalid Login Credentials";
	
	@FindBy(css = "img[alt='company-branding']")
	public WebElement brandingImage;
	
	@FindBy (xpath = "//h5[normalize-space()='Login']")
	public WebElement LoginPageTitle;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div/div[2]/img")
	public WebElement LoginPageLogo;
	
	@FindBy (xpath = "//div[@class='orangehrm-login-slot-wrapper']//div[1]//div[1]//span[1]")
	public WebElement UnRequiredFieldAlert;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/span")
	public WebElement PwdRequiredFieldAlert;
	
	@FindBy(name = "username")
	public WebElement UserName;
	
	@FindBy(name = "password")
	public WebElement PassWord;
	
	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
	public WebElement ForgotPwd;
	
	
	@FindBy (xpath = "//button[normalize-space()='Login']")
	public WebElement LoginBtn;
	
	@FindBy (xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	public WebElement inValidAlertMessage;
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[1]/div/form/div[2]/button[1]")
	public WebElement CancelBtnofForgotPwd;
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span")
	public WebElement Profile;
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")
	public WebElement Logout;
	
	public loginpageLocatorsOrangeHRM() {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	public void EnterUserName(String Username) {
		wait.until(ExpectedConditions.elementToBeClickable(UserName));
		UserName.click();
		UserName.sendKeys(Username);
	}
	public void EnterPwd(String Password) {
		wait.until(ExpectedConditions.elementToBeClickable(PassWord));
		PassWord.click();
		PassWord.sendKeys(Password);
	}
	public void ClickLoginBtn() {
		LoginBtn.click();
	}
	public void clearFields() {
		UserName.clear();
		PassWord.clear();
	}
	public void clickForgotPwd() {
		ForgotPwd.click();
	}
	public void clickCancelBtnofForgotPwd() {
		CancelBtnofForgotPwd.click();
	}
	public void clickProfile() {
		wait.until(ExpectedConditions.elementToBeClickable(Profile));
		Profile.click();
	}
	public void clickLogout() {
		wait.until(ExpectedConditions.elementToBeClickable(Logout));
		Logout.click();
	}
}
