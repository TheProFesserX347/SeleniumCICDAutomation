package seleniumEndToEnd;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.Test;

import dataProvider.TestDataProvider;

public class LandingPage extends BrowserDefaultBase {

	@Test(
			dataProvider = "sendJsonData", 
			dataProviderClass = TestDataProvider.class, 
			retryAnalyzer = listeners.RetryAnalyzer.class)
	public void landingPageTest(HashMap<String, String> jsonData) throws IOException {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.incorrectLogin(jsonData.get("eMail"));
		loginPage.login(jsonData.get("eMail"), jsonData.get("Pwd"));
		ProductSelection productSelection = loginPage.loginValidation();
		productSelection.selectProduct(jsonData.get("productCheckList"));
		productSelection.addProduct(jsonData.get("productCheckList"));
		CartCheckout cartCheckout = productSelection.goToCart();
		PaymentPage paymentPage = cartCheckout.getCartCheckout(jsonData.get("productCheckList"));
		paymentPage.getPersonalInfo();
		OrderConfirmation orderConfirmation = paymentPage.getShippingInfo();
		SignOut signOut = orderConfirmation.getOrderConfirmation();
		signOut.getSignOut();
	}
}