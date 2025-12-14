package com.swaglabs.hooks;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;

import com.swaglabs.selenium.api.base.SeleniumBase;
import com.swaglabs.selenium.api.constants.Browsers;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks extends SeleniumBase{

	@Before
	public void beforeMethod() {
		browserLaunch(Browsers.CHROME);
		//browserLaunch("FIREFOX");		
		loadUrl("https://www.saucedemo.com/");
	}
	
	@After
	public void afterMethod() {
//		quit();
	}

}
