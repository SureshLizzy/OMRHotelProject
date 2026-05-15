package com.stepdefinition;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the cancelBooking page with different scenarios
 * @since 13-05-2023
 */
public class TC6_CancelBookingStep extends BaseClass{
	
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom = new PageObjectManager();

	/**
	 * @author Logakarthick
	 * @see this method is used to cancel the booking of particular order id
	 * @since 13-05-2023
	 */
	@When("User should cancel the booking of the particular order")
	public void user_should_cancel_the_booking_of_the_particular_order() {
		pom.getMyBookingPage().clickCancelBtn();	
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify success message of cancelling a order
	 * @since 13-05-2023
	 */
	@Then("User should verify success message {string} after cancel order id")
	public void user_should_verify_success_message_after_cancel_order_id(String expMyBookingCancelMsg) {
		Assert.assertEquals("Verifying cancel msg", expMyBookingCancelMsg, pom.getMyBookingPage().getCancelMsg());
		HooksClass.scenario.log("Verifying cancel msg? exp Msg: "+expMyBookingCancelMsg+" act Msg: "+pom.getMyBookingPage().getCancelMsg());
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to cancel the booking of first available booking detail
	 * @since 13-05-2023
	 */
	@When("User should cancel the booking of first available booking detail")
	public void user_should_cancel_the_booking_of_first_available_booking_detail() {
		pom.getMyBookingPage().clickCancelBtn();
	}




}
