package com.stepdefinition;

import com.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the SelectHotel page with different scenarios
 * @since 13-05-2023
 */
public class TC3_SelectHotelStep {
	
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();
	
	/**
	 * @author Logakarthick
	 * @see this method is used to selecthotel and save the hotelname and price
	 * @since 13-05-2023
	 */
	@When("User select first hotel name and save the hotel name and the price")
	public void user_select_first_hotel_name_and_save_the_hotel_name_and_the_price() {
		pom.getSelectHotelPage().selectHotelName();
		pom.getSelectHotelPage().clickContinueBtn();
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to accept the booking alert
	 * @since 13-05-2023
	 */
	@When("User accept hotel booking alert")
	public void user_accept_hotel_booking_alert() {
	pom.getSelectHotelPage().acceptBookingAlert();
	   
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used verify the selected hotel success msg
	 * @since 13-05-2023
	 */
	@Then("User should verify selected hotel name success message {string}")
	public void user_should_verify_selected_hotel_name_success_message(String ExpBookHotelSuccessMsg) {
	    Assert.assertTrue("Book hotel success message",pom.getBookHotelPage().getBookHotelMsg().contains(ExpBookHotelSuccessMsg));
	    HooksClass.scenario.log("Book hotel success message? exp Msg: "+"true"+" Act Msg: "+pom.getBookHotelPage().getBookHotelMsg().contains(ExpBookHotelSuccessMsg));
	}

	/**
	 * @author Logakarthick
	 * @see this method is used click the price low to  high button
	 * @since 13-05-2023
	 */
	@When("User click price low to high radio button")
	public void user_click_price_low_to_high_radio_button() {
		pom.getSelectHotelPage().clickPriceLowToHigh();
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used verify all hotels  arranged in sorting order
	 * @since 13-05-2023
	 */
	@Then("User should verify all hotels arranged in sorting order")
	public void user_should_verify_all_hotels_arranged_in_sorting_order() {
		Assert.assertTrue("hotels are arranged in sorting order", pom.getSelectHotelPage().sortHotelPriceLowToHigh());
	    HooksClass.scenario.log("hotels are arranged in sorting order? exp Msg: "+"true"+" Act Msg: "+pom.getSelectHotelPage().sortHotelPriceLowToHigh());    
	}

	/**
	 * @author Logakarthick
	 * @see this method is used click the price high to low button
	 * @since 13-05-2023
	 */
	@When("User click price high to low radio button")
	public void user_click_price_high_to_low_radio_button() { 
		pom.getSelectHotelPage().clickPriceHighToLow();
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used verify all hotels  arranged in descending order
	 * @since 13-05-2023
	 */
	@Then("User should verify all hotels arranged in descending order")
	public void user_should_verify_all_hotels_arranged_in_descending_order() {
		Assert.assertTrue("hotels are arranged in descending order", pom.getSelectHotelPage().sortHotelPriceHighToLow());
	    HooksClass.scenario.log("hotels are arranged in descending order? exp Msg: "+"true"+" Act Msg: "+pom.getSelectHotelPage().sortHotelPriceHighToLow());
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used verify all hotel name ends with same room type filter
	 * @since 13-05-2023
	 */
	@Then("User should verify hotel name ends with same {string} filter is listed")
	public void user_should_verify_hotel_names_ends_with_selected_filter_is_listed(String expRoomFilterMsg) {
		Assert.assertFalse("verify hotels end with selected roomtype filter", pom.getSelectHotelPage().VerifyHotelNameEndsWithRoomType(expRoomFilterMsg));
	    HooksClass.scenario.log("verify hotels end with selected roomtype filter? exp Msg: "+"false"+" Act Msg: "+pom.getSelectHotelPage().VerifyHotelNameEndsWithRoomType(expRoomFilterMsg));
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to dismiss the booking alert
	 * @since 13-05-2023
	 */
	@When("User dismiss hotel booking alert")
	public void user_dismiss_hotel_booking_alert() {
		pom.getSelectHotelPage().dismissBookingAlert();
	}



















}
