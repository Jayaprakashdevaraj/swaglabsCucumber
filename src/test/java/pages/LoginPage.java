package pages;

import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.constants.Locators;

import io.cucumber.java.en.And;

public class LoginPage extends SeleniumBase{
	@And("Register user able to login with valis credientials {string} and {string}")
	public void register_user_able_to_login_with_valis_credientials_and(String userName, String password) {
		type(locateElement(Locators.ID, "user-name"), userName);
		type(locateElement(Locators.ID, "password"), password);
		click(locateElement(Locators.ID, "login-button"));
	}


}
