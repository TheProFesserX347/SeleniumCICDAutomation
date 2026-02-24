package seleniumEndToEnd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignOut extends ReusableAbstractClass{
	
	WebDriver driver;

	public SignOut(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Sign Out']")
	private WebElement signOut;
	
	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void getSignOut() {
		signOut.click();
		visibilityWait(toastContainer);
		System.out.println("\n" + '"' + toastContainer.getText() + '"');	
		Assert.assertEquals(toastContainer.getText(), "Logout Successfully");
		invisibilityWait(toastContainer);
	}
}