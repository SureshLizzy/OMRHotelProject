package com.stepdefinition;

import org.junit.Assert;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;
import com.pages.SelectHotelPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * @author Logakarthick
 * @see purpose of this class is to execute the BookHotel page with different scenarios
 * @since 13-05-2023
 */
public class TC4_BookHotelStep extends BaseClass {
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();
	
	/**
	 * @author Logakarthick
	 * @see saving the generated orderid
	 * @since 13-05-2023
	 */
	public static String bookingOrderId;
	/**
	 * @author Logakarthick
	 * @see this method is used to add gstDetails
	 * @param String gstRegNo, String gstRegName, String gstRegAddress
	 * @since 13-05-2023
	 */
	@When("User add GST details {string},{string} and {string} and click next")
	public void user_add_gst_details_and_and_click_next(String gstRegNo, String gstRegName, String gstRegAddress) {
		pom.getBookHotelPage().addGstdetails(gstRegNo, gstRegName, gstRegAddress);	
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to special request
	 * @param String request
	 * @since 13-05-2023
	 */
	@When("User add special request {string} and click next")
	public void user_add_special_request_and_click_next(String request) {
		pom.getBookHotelPage().addSpecialRequest(request);
	}


	/**
	 * @author Logakarthick
	 * @see this method is click next button
	 * @since 13-05-2023
	 */
	@When("User click next button")
	public void user_click_next_button() {
		baseClickBtn(pom.getBookHotelPage().getBtnNext1());
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to click radio button and add guest details
	 * @param String selectSalutation, String firstName, String lastName, String mobileNumber, String email
	 * @since 13-05-2023
	 */
	@When("User click myself radio button and add guest details  {string},{string},{string},{string} and {string}")
	public void user_click_myself_radio_button_and_add_guest_details_and(String selectSalutation, String firstName, String lastName, String mobileNumber, String email) {
		pom.getBookHotelPage().addGuestdetails(selectSalutation, firstName, lastName, mobileNumber, email);
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to add payment details
	 * @param String cardType, io.cucumber.datatable.DataTable dataTable
	 * @since 13-05-2023
	 */
	@When("User proceed the payment using {string}")
	public void user_proceed_the_payment_using(String cardType, io.cucumber.datatable.DataTable dataTable) {
		baseClickBtn(pom.getBookHotelPage().getBtnNext2());
		pom.getBookHotelPage().addPayment(cardType, dataTable);
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to verify booking confirmation message and save order id
	 * @param String expBookingConfirmSuccessMsg
	 * @since 13-05-2023
	 */
	@Then("User should verify booking confirmed message {string} and save the generated order id")
	public void user_should_verify_booking_confirmed_message_and_save_the_generated_order_id(String expBookingConfirmSuccessMsg) {
		bookingOrderId = pom.getBookingConfirmPage().getBookingOrderId();
		Assert.assertEquals("Verifying Booking Confirmation Msg", expBookingConfirmSuccessMsg, pom.getBookingConfirmPage().getBookingConfirmMsg());
		HooksClass.scenario.log("Verifying Booking Confirmation Msg? exp Msg: "+expBookingConfirmSuccessMsg+" act Msg: "+pom.getBookingConfirmPage().getBookingConfirmMsg());
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to verify same hotel is booked
	 * @since 13-05-2023
	 */
	@Then("User should verify same hotel is booked")
	public void user_should_verify_same_hotel_is_booked() {
		Assert.assertTrue("Same HotelName Verification",SelectHotelPage.hotelName.contains(pom.getBookingConfirmPage().bookedHotelName()));
		HooksClass.scenario.log("Same HotelName Verification? exp Msg: "+"true"+" act Msg: "+SelectHotelPage.hotelName);
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to six guest details error message
	 * @param String expToWhomErrorMsg, String expSalutaionErrorMsg, String expFirstNameErrorMsg, String expLastNameErrorMsg, String expContactNoErrorMsg, String expEmailErrorMsg
	 * @since 13-05-2023
	 */
	@Then("User should verify all six guest details error message {string},{string},{string},{string},{string} and {string}")
	public void user_should_verify_all_six_guest_details_error_message_and(String expToWhomErrorMsg, String expSalutaionErrorMsg, String expFirstNameErrorMsg, String expLastNameErrorMsg, String expContactNoErrorMsg, String expEmailErrorMsg) {
		Assert.assertEquals("To whom we are booking", expToWhomErrorMsg, pom.getBookHotelPage().getTextErrorMsgWhomYouAreBooking());
		HooksClass.scenario.log("To whom we are booking? exp Msg: "+expToWhomErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgWhomYouAreBooking());
		Assert.assertEquals("salutation error msg", expSalutaionErrorMsg, pom.getBookHotelPage().getTextErrorMsgSalutation());
		HooksClass.scenario.log("salutation error msg? exp Msg: "+expSalutaionErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgSalutation());
		Assert.assertEquals("verifying firstname error msg", expFirstNameErrorMsg, pom.getBookHotelPage().getTextErrorMsgFirstName());
		HooksClass.scenario.log("verifying firstname error msg? exp Msg: "+expFirstNameErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgFirstName());
		Assert.assertEquals("verifying lastname error  msg", expLastNameErrorMsg, pom.getBookHotelPage().getTextErrorMsgLastName());
		HooksClass.scenario.log("verifying lastname error  msg? exp Msg: "+expLastNameErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgLastName());
		Assert.assertTrue("verifying contact no error msg",expContactNoErrorMsg.contains(pom.getBookHotelPage().getTextErrorMsgContactNo()) );
		HooksClass.scenario.log("verifying contact no error msg? exp Msg: "+expContactNoErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgContactNo());
		Assert.assertTrue("verifying email error msg",expEmailErrorMsg.contains(pom.getBookHotelPage().getTextErrorMsgEmail()) );
		HooksClass.scenario.log("verifying email error msg? exp Msg: "+expEmailErrorMsg+" act Msg: "+pom.getBookHotelPage().getTextErrorMsgEmail());

	}



	/**
	 * @author Logakarthick
	 * @see this method is used to click next button without guest details
	 * @param String expToWhomErrorMsg, String expSalutaionErrorMsg, String expFirstNameErrorMsg, String expLastNameErrorMsg, String expContactNoErrorMsg, String expEmailErrorMsg
	 * @since 13-05-2023
	 */
	@When("User should click next button without entering guest details")
	public void user_should_click_next_button_without_entering_guest_details() {
		pom.getBookHotelPage().clickWithOutAddingGuestDetails();

	}























}
