package com.stepdefinition;

import org.junit.Assert;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the commonstep in each page in different scenarios
 * @since 13-05-2023
 */
public class CommonStep extends BaseClass {
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify  login success message
	 * @param String expLoginSuccessMsg
	 * @since 13-05-2023
	 */
	@Then("User should verify success message after login {string}")
	public void user_should_verify_success_message_after_login(String expLoginSuccessMsg) {
	    Assert.assertEquals("Verify after login success msg", expLoginSuccessMsg,pom.getExploreHotelPage().getLoginSuccessMsg());
	    HooksClass.scenario.log("Verify after login success msg? exp value: "+expLoginSuccessMsg+" Act value: "+pom.getExploreHotelPage().getLoginSuccessMsg());
	}

}
