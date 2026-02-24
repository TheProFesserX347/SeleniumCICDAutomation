package seleniumEndToEnd;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPage extends ReusableAbstractClass {

	WebDriver driver;	

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void goToUrl() throws IOException {
		Properties properties = new Properties();
		FileInputStream fileInput = new FileInputStream(System.getProperty("user.dir") + "\\GlobalData.properties");
		properties.load(fileInput);
		String urlName = properties.getProperty("url");
		driver.get(urlName);
	}

	@FindBy(css = "#userEmail")
	private WebElement userMailID;

	@FindBy(xpath = "//input[@id='userPassword']")
	private WebElement userPassword;

	@FindBy(xpath = "//input[@value='Login']")
	private WebElement userLogin;

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void login(String mailID, String password) {
		userMailID.sendKeys(mailID);
		userPassword.sendKeys(password);
		userLogin.click();
	}
	
	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public ProductSelection loginValidation() {
		visibilityWait(toastContainer);
		System.out.println("\nValid Login Text:\n" +'"' + toastContainer.getText() + '"');
		Assert.assertEquals(toastContainer.getText(), "Login Successfully");
		invisibilityWait(toastContainer);
		ProductSelection productSelection = new ProductSelection(driver);
		return productSelection;
	}
	
	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void incorrectLogin(String mailID) {
		userMailID.sendKeys(mailID);
		userPassword.sendKeys("111");
		userLogin.click();
		visibilityWait(toastContainer);
		System.out.println("\nInvalid Login Text:\n" +'"' + toastContainer.getText() + '"');
		Assert.assertEquals(toastContainer.getText(), "Incorrect email or password.");
		invisibilityWait(toastContainer);
		userMailID.clear();
		userPassword.clear();
	}
}