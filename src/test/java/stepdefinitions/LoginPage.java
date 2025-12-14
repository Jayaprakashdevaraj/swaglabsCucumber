package stepdefinitions;

import com.swaglabs.hooks.DriverContext;
import com.swaglabs.selenium.api.base.DriverManager;
import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.base.WaitConditions;
import com.swaglabs.selenium.api.constants.Locators;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class LoginPage extends SeleniumBase{

/*	private DriverContext driverContext;
	
	public LoginPage(DriverContext driverContext) {
		this.driverContext = driverContext;
	}
*/
	
//---------------------------------------------------------------------------	

/*	private DriverManager driverManager;
	
	public LoginPage(DriverManager driverManager) {
		this.driverManager = driverManager;
	}
*/

//---------------------------------------------------------------------------
	
/*	private WaitConditions wait;
	public LoginPage() {
		wait = new WaitConditions(getDriver());
	}
*/	
//---------------------------------------------------------------------------

	@Given("Enter the user Name {string}")
	public void enterUserName(String userName) {
		type(locateElement(Locators.ID, "user-name"), userName);
	}	
	@And("Type the password {string}")
	public void enterPassword(String password) {
		type(locateElement(Locators.ID, "password"), password);
	}
	@And("Click the login button")
	public void clickLoginButton() throws InterruptedException {
		click(locateElement(Locators.ID, "login-button"));
		
	}
	@Then("verify the user navigate into Home page or not")
	public void checkHomePage() {
		String pageTitle = getElementText(locateElement(Locators.XPATH, "//div[@class='app_logo']"));
		Assert.assertEquals(pageTitle, "Swag Labs");
	}
}
