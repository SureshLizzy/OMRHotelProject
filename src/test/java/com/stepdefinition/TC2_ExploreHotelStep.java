package com.stepdefinition;

import org.junit.Assert;

import com.base.BaseClass;
import com.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
/**
 * @author Logakarthick
 * @see purpose of this class is to execute the ExploreHotel page with different scenarios
 * @since 13-05-2023
 */
public class TC2_ExploreHotelStep extends BaseClass {
	
	/**
	 * @author Logakarthick
	 * @see creation of object reference for PageObjectManager
	 * @since 13-05-2023
	 */
	PageObjectManager pom= new PageObjectManager();
	
	/**
	 * @author Logakarthick
	 * @see this method is used to search hotel
	 * @param String statename, String cityname, Sting roomType, String checkInDate, String CheckOutDate, String noOfRoom, String noofAdult, String noOfChildren
	 * @since 13-05-2023
	 */
	@When("User search hotels {string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_search_hotels_and(String stateName, String cityName, String roomType, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult, String noOfChildren) {
	   pom.getExploreHotelPage().exploreHotel(stateName, cityName, roomType, checkInDate, checkOutDate, noOfRoom, noOfAdult, noOfChildren);
	 
	}
	@Then("User should verify after search hotel success message {string}")
	public void user_should_verify_after_search_hotel_success_message(String expSearchHotelSuccessMsg) {
		Assert.assertEquals("Select Hotel success msg", expSearchHotelSuccessMsg, pom.getSelectHotelPage().getSelectHotelSuccessMsg());    
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to search hotel with mandatory fields
	 * @param String statename, String cityname, String checkInDate, String CheckOutDate, String noOfRoom, String noofAdult
	 * @since 13-05-2023
	 */
	@When("User search hotels with only mandatory fields {string},{string},{string}{string},{string} and {string}")
	public void user_search_hotels_with_only_mandatory_fields_and(String stateName, String cityName, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult) {
	  pom.getExploreHotelPage().exploreHotel(stateName, cityName, checkInDate, checkOutDate, noOfRoom, noOfAdult);  
	}

	/**
	 * @author Logakarthick
	 * @see this method is used to search hotel without entering any fields
	 * @since 13-05-2023
	 */
	@When("User search hotels without entering any fields")
	public void user_search_hotels_without_entering_any_fields() {
		pom.getExploreHotelPage().clickSearchBtn();   
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to all six error message
	 * @since 13-05-2023
	 */
	@Then("User should verify all six error message {string},{string},{string},{string},{string} and {string}")
	public void user_should_verify_all_six_error_message_and(String expStateErrorMsg, String expCityErrorMsg, String expCheckInErrorMsg, String expCheckOutErrorMsg, String expNoHotelErrorMsg, String expNoAdultErrorMsg) {
	    Assert.assertEquals("verify state error msg", expStateErrorMsg, pom.getExploreHotelPage().getStateErrorMsg());
	    HooksClass.scenario.log("verify state error msg? exp Msg: "+expStateErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getStateErrorMsg());
	    Assert.assertEquals("verify city error msg", expCityErrorMsg, pom.getExploreHotelPage().getCityErrorMsg());
	    HooksClass.scenario.log("verify city error msg? exp Msg: "+expCityErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getCityErrorMsg());
	    Assert.assertEquals("verify checkin error msg", expCheckInErrorMsg, pom.getExploreHotelPage().getCheckInErrorMsg());
	    HooksClass.scenario.log("verify checkin error msg? exp Msg: "+expCheckInErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getCheckInErrorMsg());
	    Assert.assertEquals("verify checkout error msg", expCheckOutErrorMsg, pom.getExploreHotelPage().getCheckOutErrorMsg());
	    HooksClass.scenario.log("verify checkout error msg? exp Msg: "+expCheckOutErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getCheckOutErrorMsg());
	    Assert.assertEquals("verify no of room error msg", expNoHotelErrorMsg, pom.getExploreHotelPage().getNoOfRoomErrorMsg());
	    HooksClass.scenario.log("verify no of room error msg? exp Msg: "+expNoHotelErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getNoOfRoomErrorMsg());
	    Assert.assertEquals("verify no of adult error msg", expNoAdultErrorMsg, pom.getExploreHotelPage().getNoOfAdultsErrorMsg());
	    HooksClass.scenario.log("verify no of adult error msg? exp Msg: "+expNoAdultErrorMsg+" Act Msg: "+pom.getExploreHotelPage().getNoOfAdultsErrorMsg());
	}

	
	/**
	 * @author Logakarthick
	 * @see this method is used to search hotel with all roomtype 
	 * @param String statename, String cityname, Sting roomType, String checkInDate, String CheckOutDate, String noOfRoom, String noofAdult, String noOfChildren
	 * @since 13-05-2023
	 */
	@When("User search hotels with all room type {string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_search_hotels_with_all_room_type_and(String stateName, String cityName, String roomType, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult, String noOfChildren) {
	   pom.getExploreHotelPage().exploreHotel(stateName, cityName, roomType, checkInDate, checkOutDate, noOfRoom, noOfAdult, noOfChildren);
	}
	
	/**
	 * @author Logakarthick
	 * @see this method is used to verify the roomtype filter is selected 
	 * @param String expRoomtype filter
	 * @since 13-05-2023
	 */
	@Then("User should verify same {string} filter is selected")
	public void user_should_verify_same_filter_is_selected(String expRoomTypeMsg) {
		Assert.assertEquals("Verifying roomtype filter",expRoomTypeMsg, pom.getSelectHotelPage().getRoomTypeMsg());
		HooksClass.scenario.log("verify roomtype error msg? exp Msg: "+expRoomTypeMsg+" Act Msg: "+pom.getSelectHotelPage().getRoomTypeMsg());
	}










}
