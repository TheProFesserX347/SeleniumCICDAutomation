package seleniumEndToEnd;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentPage extends ReusableAbstractClass {

	WebDriver driver;

	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//select[@class='input ddl'])[1]")
	private WebElement expiryMonth;

	@FindBy(xpath = "(//select[@class='input ddl'])[2]")
	private WebElement expiryYear;

	@FindBy(xpath = "(//input[@type='text'])[2]")
	private WebElement cvv;

	@FindBy(xpath = "(//input[@type='text'])[3]")
	private WebElement nameOnCard;

	@FindBy(xpath = "//input[@name='coupon']")
	private WebElement coupon;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement applyCoupon;

	@FindBy(xpath = "(//input[@name='coupon'])/following-sibling::p")
	private WebElement couponCheckout;

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	private WebElement shippingCountry;

	@FindBy(xpath = "//span[@class='ng-star-inserted']")
	private List<WebElement> countryDropdown;

	@FindBy(css = ".action__submit")
	private WebElement placeOrder;

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void getPersonalInfo() {
		Select expiryDateMonth = new Select(expiryMonth);
		expiryDateMonth.selectByVisibleText("10");
		Select expiryDateYear = new Select(expiryYear);
		expiryDateYear.selectByVisibleText("29");
		cvv.sendKeys("232134567");
		nameOnCard.sendKeys("KokaModda");
		coupon.sendKeys("automation");
		coupon.sendKeys(Keys.ESCAPE);
		clickableWait(applyCoupon);
		applyCoupon.click();
		visibilityWait(couponCheckout);
		System.out.println("\nInvalid Coupon Checkout Message :\n" + couponCheckout.getText());
		clickableWait(coupon);
		coupon.clear();
		coupon.sendKeys("rahulshettyacademy");
		coupon.sendKeys(Keys.ESCAPE);
		clickableWait(applyCoupon);
		applyCoupon.click();
		visibilityWait(couponCheckout);
		System.out.println("\nValid Coupon Checkout Message :\n" + couponCheckout.getText());
	}

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public OrderConfirmation getShippingInfo() {
		shippingCountry.sendKeys("Uni");
		countryDropdown.stream().filter(text -> text.getText().equalsIgnoreCase("United Kingdom")).findFirst()
				.ifPresent(WebElement::click);
		placeOrder.click();
		visibilityWait(toastContainer);
		System.out.println("\n" + '"' + toastContainer.getText() + '"');
		Assert.assertEquals(toastContainer.getText(), "Order Placed Successfully");
		invisibilityWait(toastContainer);
		OrderConfirmation orderConfirmation =new OrderConfirmation(driver);
		return orderConfirmation;
	}
}