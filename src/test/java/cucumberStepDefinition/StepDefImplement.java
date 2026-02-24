package cucumberStepDefinition;

import java.io.IOException;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import seleniumEndToEnd.BrowserDefaultBase;
import seleniumEndToEnd.CartCheckout;
import seleniumEndToEnd.LoginPage;
import seleniumEndToEnd.OrderConfirmation;
import seleniumEndToEnd.PaymentPage;
import seleniumEndToEnd.ProductSelection;
import seleniumEndToEnd.SignOut;

public class StepDefImplement extends BrowserDefaultBase {

	public LoginPage loginPage;
	public ProductSelection productSelection;
	public CartCheckout cartCheckout;
	public PaymentPage paymentPage;
	public OrderConfirmation orderConfirmation;
	public SignOut signOut;

	@Given("User lands on the LoginPage of ECommerce Website")
	public void User_lands_on_the_LoginPage_of_ECommerce_Website() throws IOException {

		loginPage = navigateToUrl();
	}

	@Given("^User logs in with Username (.+) and Password (.+)$")
	public void User_logs_in_with_Username_and_Password(String username, String password) {

		loginPage.login(username, password);
		productSelection = loginPage.loginValidation();
	}

	@When("^User adds a Product (.+) to the cart$")
	public void User_adds_a_Product_to_cart(String productList) {

		productSelection.selectProduct(productList);
		productSelection.addProduct(productList);
	}

	// Can use @When or @And since they belong to same Step Definition
	@When("^User verifies the same Product (.+) is added to the cart$")
	public void User_verifies_the_same_Product_is_added_to_cart(String productList) {

		cartCheckout = productSelection.goToCart();
		paymentPage = cartCheckout.getCartCheckout(productList);
	}

	@And("User provides Card and Address Details")
	public void User_provides_Card_and_Address_Details() {

		paymentPage.getPersonalInfo();
		orderConfirmation = paymentPage.getShippingInfo();
	}

	@Then("{string} Confirmation Message is displayed")
	public void Confirmation_Message_is_displayed(String string) {

		signOut = orderConfirmation.getOrderConfirmation();
	}

	@And("User is signed out of the ECommerce Page")
	public void User_is_signed_out_of_ECommerce_Page() {

		signOut.getSignOut();
		driver.quit();
	}

	@Given("^User logs in with incorrect Username (.+) and get Error Code$")
	public void User_get_Error_Code(String username) {
		
		loginPage.incorrectLogin(username);
		driver.quit();
	}
}