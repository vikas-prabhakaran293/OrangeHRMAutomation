package locators;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClassOrangeHRM.BaseClass;

public class PIMLocators extends BaseClass{
	WebDriverWait wait;
	JavascriptExecutor executor = (JavascriptExecutor)driver;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span")
	public WebElement PIMinMenu;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]/a")
	public WebElement AddEmployee;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[2]")
	public WebElement EmployeeList;
	@FindBy(name = "firstName")
	public WebElement FirstName;
	@FindBy(name = "lastName")
	public WebElement LastName;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span")
	public WebElement CreateCredentialsToggle;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[1]/div/div[2]/input")
	public WebElement Username;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input")
	public WebElement Password;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input")
	public WebElement ConfirmPassword;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[2]/div/div[2]/div[2]/div[2]/div/label")
	public WebElement StatusDisabled;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[2]/div/div[2]/div[1]/div[2]/div/label")
	public WebElement StatusEnabled;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]")
	public WebElement SaveBtn;
	@FindBy(xpath = "//*[@id=\"oxd-toaster_1\"]/div/div[1]/div[2]/p[2]")
	public WebElement ConfirmationMsg;
	@FindBy(className = "oxd-form-loader")
	public WebElement Loader;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[2]/div[1]/div/div[2]/div/div/input")
	public WebElement DOB;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[2]/div[2]/div/div[2]/div[1]/div[2]/div/label")
	public WebElement GenderMale;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[2]/div[2]/div/div[2]/div[2]/div[2]/div/label")
	public WebElement GenderFemale;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[4]/button")
	public WebElement DetailsPageSaveBtn;
	@FindBy(css = "input[placeholder='Type for hints...']")
	public WebElement EmployeeNameFilter;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
	public WebElement SearchBtn;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")
	public WebElement NoOfRecords;
	@FindBy(css = "div.oxd-table-body")
	public WebElement SearchedRecords;
	
	public PIMLocators() {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	public void clickPIMinMenu() {
		PIMinMenu.click();
	}
	public void clickAddEmployee() {
		AddEmployee.click();
	}
	public void clickEmployeeList() {
		executor.executeScript("arguments[0].scrollIntoView(true);",EmployeeList);
		EmployeeList.click();
	}
	public void createCredentialsToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(CreateCredentialsToggle));
		CreateCredentialsToggle.click();
	}
	public void EnterFirstName(String firstName) {
		wait.until(ExpectedConditions.invisibilityOf((Loader)));
		wait.until(ExpectedConditions.visibilityOf((FirstName)));
		wait.until(ExpectedConditions.elementToBeClickable(FirstName));
		FirstName.click();
		FirstName.sendKeys(firstName);
	}
	public void EnterLastName(String lastName) {
		wait.until(ExpectedConditions.visibilityOf((LastName)));
		wait.until(ExpectedConditions.elementToBeClickable(LastName));
		LastName.click();
		LastName.sendKeys(lastName);
	}
	
	public void EnterUsername(String userName) {
		wait.until(ExpectedConditions.visibilityOf((Username)));
		wait.until(ExpectedConditions.elementToBeClickable(Username));
		Username.click();
		Username.sendKeys(userName);
	}
	public void EntePassword(String password) {
		wait.until(ExpectedConditions.visibilityOf((Password)));
		wait.until(ExpectedConditions.elementToBeClickable(Password));
		Password.click();
		Password.sendKeys(password);
	}
	public void EnteConfirmPassword(String confirmpassword) {
		wait.until(ExpectedConditions.elementToBeClickable(ConfirmPassword));
		ConfirmPassword.click();
		ConfirmPassword.sendKeys(confirmpassword);
	}
	public void ClickEnabled() {
		wait.until(ExpectedConditions.elementToBeClickable(StatusEnabled));
		StatusEnabled.click();
	}
	public void ClickDisabled() {
		wait.until(ExpectedConditions.elementToBeClickable(StatusDisabled));
		StatusDisabled.click();
	}
	public void ClickSaveBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(SaveBtn));
		SaveBtn.click();
	}
	public void EnterDOB(String DateofBirth) {
		wait.until(ExpectedConditions.invisibilityOf((Loader)));
		wait.until(ExpectedConditions.elementToBeClickable(DOB));
		DOB.clear();
		DOB.sendKeys(DateofBirth);
	}
	public void ClickGenderFemale() {
		wait.until(ExpectedConditions.elementToBeClickable(GenderFemale));
		GenderFemale.click();
	}
	public void ClickGenderMale() {
		wait.until(ExpectedConditions.elementToBeClickable(GenderMale));
		GenderMale.click();
	}
	public void ClickDetailsPageSaveBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(DetailsPageSaveBtn));
		DetailsPageSaveBtn.click();
	}
	public void EnterEmployeeName(String employeeName) {
		wait.until(ExpectedConditions.invisibilityOf((Loader)));
		wait.until(ExpectedConditions.visibilityOf((EmployeeNameFilter)));
		wait.until(ExpectedConditions.elementToBeClickable(EmployeeNameFilter));
		EmployeeNameFilter.click();
		EmployeeNameFilter.sendKeys(employeeName);
	}
	public void ClickSearchBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(SearchBtn));
		SearchBtn.click();
	}
	
}