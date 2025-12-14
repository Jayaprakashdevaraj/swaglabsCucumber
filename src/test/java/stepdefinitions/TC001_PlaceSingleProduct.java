package stepdefinitions;

import static org.testng.Assert.assertEquals;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.constants.Locators;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class TC001_PlaceSingleProduct extends SeleniumBase{
private WebElement requiredProdcuct;
	
	@And("Register user able to login with valis credientials {string} and {string}")
	public void register_user_able_to_login_with_valis_credientials_and(String userName, String password) {
		type(locateElement(Locators.ID, "user-name"), userName);
		type(locateElement(Locators.ID, "password"), password);
		click(locateElement(Locators.ID, "login-button"));
	}
	
	@And("User want to purchase {string} product and add to bag")
	public void addToBag(String productName) {
	    requiredProdcuct = locateElement(Locators.XPATH, "//div[text()='"+productName+"']/following::button");
	    click(requiredProdcuct);
	}
	@And("User confirm the added product and checkout with purchase details")
	public void checkoutWithPurchaseDetails(DataTable dataTable) {
	//	String elementText = getElementText(requiredProdcuct);
	//	Assert.assertEquals(elementText, "Remove", "Product not added to cart");
		
		click(locateElement(Locators.XPATH, "//a[@class='shopping_cart_link']"));
		click(locateElement(Locators.ID, "checkout"));
		
		List<WebElement> checkoutFields = locateElements(Locators.XPATH, "//input[@class='input_error form_input']");
		List<Map<String,String>> asMaps = dataTable.asMaps();
		for (Map<String, String> map : asMaps) {
/*			checkoutFields.get(0).sendKeys(map.get("firstName"));
			checkoutFields.get(1).sendKeys(map.get("lastName"));
			checkoutFields.get(2).sendKeys(map.get("postalCode"));
*/			type(checkoutFields.get(0), map.get("firstName"));
			type(checkoutFields.get(1), map.get("lastName"));
			type(checkoutFields.get(2), map.get("postalCode"));
		}
	
		
		click(locateElement(Locators.ID, "continue"));
	}
	@Then("User able to validate and confirm the added product is correct or not")
	public void user_able_to_validate_and_confirm_the_added_product_is_correct_or_not() {
		String checkoutproduct = getElementText(locateElement(Locators.XPATH, "//div[@class='inventory_item_name']"));
		Assert.assertEquals(checkoutproduct, "Sauce Labs Backpack", "Product not added to cart");
	}


	
}
