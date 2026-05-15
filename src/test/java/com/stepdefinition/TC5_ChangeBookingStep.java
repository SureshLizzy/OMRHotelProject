package com.stepdefinition;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the changeBooking page with different scenarios
 * @since 13-05-2023
 */

public class TC5_ChangeBookingStep extends BaseClass {
	
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();

	/**
	 * @author Logakarthick
	 * @see this method is used to enter the generated order id
	 * @since 13-05-2023
	 */
	@When("User enter the generated order id")
	public void user_enter_the_generated_order_id() {
		pom.getMyBookingPage().orderIdSearchBox(TC4_BookHotelStep.bookingOrderId);	
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify the same order id is present
	 * @since 13-05-2023
	 */
	@Then("User should verify the same order id is present")
	public void user_should_verify_the_same_order_id_is_present() {
		Assert.assertEquals("Verifying same orderid in MyBooking page", pom.getBookingConfirmPage().orderId, pom.getMyBookingPage().getMyBookingOrderId());
		HooksClass.scenario.log("Verifying same orderid in MyBooking page? exp Msg: "+pom.getBookingConfirmPage().orderId+" act Msg: "+pom.getMyBookingPage().getMyBookingOrderId());

	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify the same price is present
	 * @since 13-05-2023
	 */
	@Then("User should verify the same price is present")
	public void user_should_verify_the_same_price_is_present() {
		Assert.assertEquals("Verifying same price is present in MyBooking page", pom.getSelectHotelPage().hotelprice, pom.getMyBookingPage().myBookingHotelPrice());
		HooksClass.scenario.log("Verifying same price is present in MyBooking page? exp Msg: "+pom.getSelectHotelPage().hotelprice+" act Msg: "+pom.getMyBookingPage().myBookingHotelPrice());

	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to enter the existing order id
	 * @param String orderId
	 * @since 13-05-2023
	 */
	@When("User enter the existing order id {string}")
	public void user_enter_the_existing_order_id(String orderId) {
		pom.getMyBookingPage().orderIdSearchBox(orderId);  
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to edit change booking date
	 * @param String editCheckInDate
	 * @since 13-05-2023
	 */
	@When("User edit booking date {string}")
	public void user_edit_booking_date(String editCheckInDate) {
		pom.getMyBookingPage().clickEditBtn();
		pom.getMyBookingPage().editDateCheckIn(editCheckInDate);
		pom.getMyBookingPage().clickConfirmBtn();
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to navigate to my booking page
	 * @since 13-05-2023
	 */
	@When("User navigate to my booking page")
	public void user_navigate_to_my_booking_page() {
		pom.getMyBookingPage().navigatingToMybookingFromExploreHotel();  
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify my bookings success message
	 * @param String expBookingsSuccessMsg
	 * @since 13-05-2023
	 */
	@Then("User should verify success message {string} after navigating to my bookings page")
	public void user_should_verify_success_message_after_navigating_to_my_bookings_page(String expBookingsSuccessMsg) {
		Assert.assertTrue("verifying bookings success message",pom.getMyBookingPage().getBookingsMsg().contains(expBookingsSuccessMsg));
		HooksClass.scenario.log("verifying bookings success message? exp Msg: "+"true"+" act Msg: "+pom.getMyBookingPage().getBookingsMsg().contains(expBookingsSuccessMsg));
	  }
	
	/**
	 * @author Logakarthick
	 * @see this method is used to edit the first available order id
	 * @param String editCheckInDate
	 * @since 13-05-2023
	 */
	@When("User edit booking date {string} of first available order detail")
	public void user_edit_booking_date_of_first_available_order_detail(String editCheckInDate) {
		pom.getMyBookingPage().clickEditBtn();
		pom.getMyBookingPage().editDateCheckIn(editCheckInDate);   
		pom.getMyBookingPage().clickConfirmBtn();
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify updated success message
	 * @param String expUpdateSuccessMsg
	 * @since 13-05-2023
	 */
	@Then("User should verify success message {string} after updating")
	public void user_should_verify_success_message_after_updating(String expUpdateSuccessMsg) {
		Assert.assertEquals("Verifying update booking", expUpdateSuccessMsg, pom.getMyBookingPage().getUpdatedMsg()); 
		HooksClass.scenario.log("Verifying update booking? exp Msg: "+expUpdateSuccessMsg+" act Msg: "+pom.getMyBookingPage().getUpdatedMsg());

	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify same hotel is booked in my bookings
	 * @since 13-05-2023
	 */
	@Then("User should verify same hotel is booked in bookings page")
	public void user_should_verify_same_hotel_is_booked_in_bookings_page() {
		Assert.assertTrue("Same HotelName Verification", pom.getSelectHotelPage().hotelName.contains(pom.getMyBookingPage().getMyBookingHotelName()));
		HooksClass.scenario.log("Same HotelName Verification? exp Msg: "+"true"+" act Msg: "+pom.getSelectHotelPage().hotelName.contains(pom.getMyBookingPage().getMyBookingHotelName()));

	}




}
