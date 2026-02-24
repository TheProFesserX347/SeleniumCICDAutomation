package seleniumEndToEnd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderConfirmation extends ReusableAbstractClass {

	WebDriver driver;

	public OrderConfirmation(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".hero-primary")
	private WebElement orderConfirmationMessage;

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public SignOut getOrderConfirmation() {
		visibilityWait(orderConfirmationMessage);
		System.out.println("\nOrder Confirmation Message:\n" + orderConfirmationMessage.getText());
		Assert.assertTrue(orderConfirmationMessage.getText().equalsIgnoreCase("Thankyou for the order."));
		SignOut signOut = new SignOut(driver);
		return signOut;
	}
}