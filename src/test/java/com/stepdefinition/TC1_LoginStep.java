package com.stepdefinition;


import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the Login with different scenarios
 * @since 13-05-2023
 */
public class TC1_LoginStep extends BaseClass {
	
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();

	/**
	 * @author Logakarthick
	 * @see this method is used to get OMR Branch hotel page
	 * @since 13-05-2023
	 */
	@Given("User is on OMR Branch hotel page")
	public void user_is_on_omr_branch_hotel_page() throws FileNotFoundException, IOException {	  
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to enter the username and password as string and click login button
	 * @param String userName and String password
	 * @since 13-05-2023
	 */
	@When("User login {string},{string}")
	public void user_login(String userName, String password) {
		pom.getLoginPage().login(userName, password);

	}

	/**
	 * @author Logakarthick
	 * @see this method is used to enter the username and password as string and press Enter Key
	 * @param String userName and String password
	 * @since 13-05-2023
	 */
	@When("User login {string},{string} with Enter key")
	public void user_login_with_enter_key(String userName, String password) {
		pom.getLoginPage().loginWithEnterKey(userName, password);    
	}

	/**
	 * @author Logakarthick
	 * @see this method is used 
	 * @param String userName and String password
	 * @since 13-05-2023
	 */
	@Then("User should verify error message after login {string}")
	public void user_should_verify_error_message_after_login(String expLoginErrorMsg) {
		Assert.assertTrue("Verify after login errormsg",pom.getLoginPage().getLoginErrorMsg().contains(expLoginErrorMsg));  
		HooksClass.scenario.log("Verify after login errormsg? exp Msg: "+expLoginErrorMsg+" Act Msg: "+pom.getLoginPage().getLoginErrorMsg());
	}







}
