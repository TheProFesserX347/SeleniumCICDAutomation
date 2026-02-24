package seleniumEndToEnd;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSelection extends ReusableAbstractClass {

	WebDriver driver;

	public ProductSelection(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".col-lg-4")
	private List<WebElement> productList;

	@FindBy(css = ".ng-animating")
	private WebElement loadingScreen;

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public WebElement selectProduct(String productCheckList) {
		visibilityListWait(productList);
		WebElement productFound = productList.stream()
				.filter(a -> a.findElement(By.xpath(".//div[contains(@class,'card-body')]/descendant::b")).getText()
						.equalsIgnoreCase(productCheckList))
				.findFirst().orElse(null);
		return productFound;
	}

	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void addProduct(String productCheckList) {
		selectProduct(productCheckList).findElement(By.xpath("(.//button[@class='btn w-10 rounded'])")).click();
		visibilityWait(toastContainer);
		System.out.println("\n" + '"' + toastContainer.getText() + '"' + " : " + productCheckList);
		Assert.assertEquals(toastContainer.getText(), "Product Added To Cart");
		invisibilityWait(toastContainer);
	}
}