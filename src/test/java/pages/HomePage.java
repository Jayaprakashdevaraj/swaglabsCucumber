package pages;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.constants.Locators;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

public class HomePage extends SeleniumBase {
	
	private List<WebElement> elements;
	private WebElement requiredProdcuct;
	
	
	@And("User want to purchase {string} product and add to bag")
	public void addToBag(String productName) {
	    requiredProdcuct = locateElement(Locators.XPATH, "//div[text()='"+productName+"']/following::button");
	    click(requiredProdcuct);
	}
	
	public void getAllProducts() {
		List<WebElement> elements = locateElements(Locators.XPATH, "//div[@class='inventory_item_label']//div");
		for (WebElement allproductsname : elements) {
			System.out.println(getElementText(allproductsname));
		}
	}

	@Given("User want to multiple purchase {string} product and add to bag")
	public void user_want_to_multiple_purchase_product_and_add_to_bag(String productName) {
		List<WebElement> elements = locateElements(Locators.XPATH, "//div[@class='inventory_item_label']//div");
		String idValue= "add-to-cart-"+productName.toLowerCase().replace(" ", "-");
		for (WebElement webElement : elements) {
			if(getElementText(webElement).equals(productName)) {
				click(locateElement(Locators.ID, idValue));
			}
		}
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


}
