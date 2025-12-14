package com.swaglabs.hooks;

import org.openqa.selenium.WebDriver;

import com.swaglabs.selenium.api.base.DriverManager;
import com.swaglabs.selenium.api.base.SeleniumBase;

public class DriverContext {
	
	private final DriverManager driverManager;
    private SeleniumBase seleniumBase;

    // PicoContainer will construct this and inject DriverManager if it's a parameter in Hooks' constructor
    public DriverContext() {
        this.driverManager = new DriverManager();
    }

    public DriverManager getDriverManager() {
        return driverManager;
    }

    // call this after driver is created
    public void initSeleniumBase() {
        this.seleniumBase = new SeleniumBase();
    }

    public SeleniumBase getSeleniumBase() {
        return seleniumBase;
    }
}

	
	
	
	

