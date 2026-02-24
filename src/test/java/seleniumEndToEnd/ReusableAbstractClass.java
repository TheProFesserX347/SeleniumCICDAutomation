package seleniumEndToEnd;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ReusableAbstractClass {

	public WebDriver driver;
	WebDriverWait containerWait;

	public ReusableAbstractClass(WebDriver driver) {
		this.driver=driver;
		this.containerWait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@id='toast-container']")
	protected WebElement toastContainer;

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	private WebElement cart;

	public void visibilityListWait(List<WebElement> appearListElement) {
		containerWait.until(ExpectedConditions.visibilityOfAllElements(appearListElement));
	}

	public void visibilityWait(WebElement appearElement) {
		containerWait.until(ExpectedConditions.visibilityOf(appearElement));
	}

	public void invisibilityWait(WebElement disappearElement) {
		containerWait.until(ExpectedConditions.invisibilityOf(disappearElement));
	}
	
	public void clickableWait(WebElement clickElement) {
		containerWait.until(ExpectedConditions.elementToBeClickable(clickElement));
	}

	public WebElement returnToastContainer() {
		return toastContainer;
	}

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public CartCheckout goToCart() {
		clickableWait(cart);
		cart.click();
		CartCheckout cartCheckout = new CartCheckout(driver);
		return cartCheckout;
	}
}