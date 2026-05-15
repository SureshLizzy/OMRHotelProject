package com.stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;


import com.base.BaseClass;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * @author Logakarthick
 * @see purpose of this class is to launch the browser and take screenshots when test scenario fails and close the browser after
 * @since 13-05-2023
 */

public class HooksClass extends BaseClass {
	
	
	static Scenario scenario;
	@Before
	public void beforeScenario(Scenario sc) throws FileNotFoundException, IOException {
		scenario=sc;
		baseGetBrowser(getPropertyFileValue("browser"));
		baseLoadUrl(getPropertyFileValue("url"));
		baseMaximizeBrowser();
		baseImplicitWait(); 

	}
	
	@After
	public void afterScenario(Scenario scenario) {
		boolean b = scenario.isFailed();
		if(b) {
			scenario.attach(screenShot(), "image/png", "Every failed scenario");
		}
	baseCloseBrowser();
		}
}
