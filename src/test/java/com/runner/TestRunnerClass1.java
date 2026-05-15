package com.runner;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.base.BaseClass;
import com.reports.Reporting;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


/**
 * @author Logakarthick
 * @see purpose of this class is to run the configure and run the test as junit test
 * @since 13-05-2023
 */
@RunWith(Cucumber.class)
@CucumberOptions(monochrome=true,tags="Explore",plugin= {"pretty","json:target\\output.json"},dryRun=false,features="src/test/resources",glue="com.stepdefinition")
public class TestRunnerClass1 extends BaseClass {
	
	/**
	 * @author Logakarthick
	 * @see this method is used to set the browser as chrome
	 * @since 13-05-2023
	 */
//	@BeforeClass
	public static void beforeClass() {
		System.setProperty("browser", "chrome");
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to generate jvm reports
	 * @since 13-05-2023
	 */
	@AfterClass
	public static void afterClass() throws FileNotFoundException, IOException {
		Reporting.generateJvmReports(getProjectPath() +getPropertyFileValue("jsonPath"));
	}

}

