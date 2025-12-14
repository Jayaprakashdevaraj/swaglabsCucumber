package pages;

import org.testng.Assert;

import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.constants.Locators;

import io.cucumber.java.en.Then;

public class CheckoutOverview extends SeleniumBase{

	@Then("User able to validate and confirm the all {string} producta are added or not")
	public void user_able_to_validate_and_confirm_the_all_producta_are_added_or_not(String product_Name) {
		String checkoutproduct = getElementText(locateElement(Locators.XPATH, "//div[@class='inventory_item_name']"));
		Assert.assertEquals(checkoutproduct, product_Name, "Product not added to cart");

	}

}
