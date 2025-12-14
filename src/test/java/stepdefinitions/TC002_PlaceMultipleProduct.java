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

public class TC002_PlaceMultipleProduct extends SeleniumBase{
	private WebElement requiredProdcuct;
	
	

	@Then("User able to validate and confirm the all multiple producta are added or not")
	public void user_able_to_validate_and_confirm_the_all_multiple_producta_are_added_or_not() {
		String checkoutproduct = getElementText(locateElement(Locators.XPATH, "//div[@class='inventory_item_name']"));
		Assert.assertEquals(checkoutproduct, "Sauce Labs Backpack", "Product not added to cart");

	}

}