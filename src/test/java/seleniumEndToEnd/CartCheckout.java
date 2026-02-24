package seleniumEndToEnd;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartCheckout extends ReusableAbstractClass {

	WebDriver driver;

	public CartCheckout(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	private List<WebElement> cartItems;

	@FindBy(css = ".totalRow button")
	private WebElement checkoutButton;

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public PaymentPage getCartCheckout(String productCheckList) {
		visibilityListWait(cartItems);
		Boolean productMatch = cartItems.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productCheckList));
		Assert.assertTrue(productMatch);
		checkoutButton.click();
		System.out.println("\nCheckout Completed:\n" + productCheckList);
		PaymentPage paymentPage = new PaymentPage(driver);
		return paymentPage;
	}
}