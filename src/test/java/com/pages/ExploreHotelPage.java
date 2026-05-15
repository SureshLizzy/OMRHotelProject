package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of explore hotel page following POM design pattern
 * @since 13-05-2023
 */
public class ExploreHotelPage extends BaseClass {

	public ExploreHotelPage() {
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath="//a[contains(text(),'Welcome Logakarthickchander')]")
	private  WebElement textSuccessLoginMsg;

	@FindBy(xpath="//a[contains(text(),'My Account')]")
	private  WebElement myAccount;

	@FindBy(id="state")
	private  WebElement ddnState;

	@FindBy(xpath="//select[@id='city']")
	private  WebElement ddnCity;

	@FindBy(id="room_type")
	private  WebElement ddnRoomType;

	@FindBy(xpath="//input[@name='check_in']")
	private  WebElement ddnCheckIn;

	@FindBy(name="check_out")
	private  WebElement ddnCheckOut;

	@FindBy(id="no_rooms")
	private  WebElement ddnNoOfRoom;

	@FindBy(id="no_adults")
	private  WebElement ddnNoOfAdults;

	@FindBy(id="no_child")
	private  WebElement ddnNoOfChildren;

	@FindBy(id="hotelsearch_iframe")
	private  WebElement iframe;

	@FindBy(id="searchBtn")
	private  WebElement btnSearch;

	@FindBy(xpath="//div[text()='Please select state']")
	private  WebElement errorMsgState;

	@FindBy(id="invalid-city")
	private  WebElement errorMsgCity;

	@FindBy(id="invalid-check_in")
	private  WebElement errorMsgCheckIn;

	@FindBy(id="invalid-check_out")
	private  WebElement errorMsgCheckOut;

	@FindBy(id="invalid-no_rooms")
	private  WebElement errorMsgNoOfRoom;

	@FindBy(id="invalid-no_adults")
	private  WebElement errorMsgNoOfAdults;

	@FindBy(xpath="//h3[contains(text(),'Booking')]")
	private WebElement bookingHotelPortal;


	public WebElement getBookingHotelPortal() {
		return bookingHotelPortal;
	}



	public WebElement getErrorMsgState() {
		return errorMsgState;
	}

	public WebElement getErrorMsgCity() {
		return errorMsgCity;
	}

	public WebElement getErrorMsgCheckIn() {
		return errorMsgCheckIn;
	}

	public WebElement getErrorMsgCheckOut() {
		return errorMsgCheckOut;
	}

	public WebElement getErrorMsgNoOfRoom() {
		return errorMsgNoOfRoom;
	}

	public WebElement getErrorMsgNoOfAdults() {
		return errorMsgNoOfAdults;
	}

	public WebElement getTextSuccessLoginMsg() {
		return textSuccessLoginMsg;
	}

	public WebElement getMyAccount() {
		return myAccount;
	}

	public WebElement getDdnState() {
		return ddnState;
	}

	public WebElement getDdnCity() {
		return ddnCity;
	}

	public WebElement getDdnRoomType() {
		return ddnRoomType;
	}

	public WebElement getDdnCheckIn() {
		return ddnCheckIn;
	}

	public WebElement getDdnCheckOut() {
		return ddnCheckOut;
	}

	public WebElement getDdnNoOfRoom() {
		return ddnNoOfRoom;
	}

	public WebElement getDdnNoOfAdults() {
		return ddnNoOfAdults;
	}

	public WebElement getDdnNoOfChildren() {
		return ddnNoOfChildren;
	}

	public WebElement getIframe() {
		return iframe;
	}

	public WebElement getBtnSearch() {
		return btnSearch;
	}


	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the login success message
	 *  @return this method returns actual login success message in string
	 *  @since 13-05-2023
	 */
	public String getLoginSuccessMsg() {
		

		String actLoginSuccessMsg = baseGetText(getTextSuccessLoginMsg());

		return actLoginSuccessMsg;
	}


	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the state error message
	 *  @return this method returns actual state error message in string
	 *  @since 13-05-2023
	 */
	public String getStateErrorMsg() {
		String actStateErrorMsg = baseGetText(getErrorMsgState());
		return actStateErrorMsg;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the city error message
	 *  @return this method returns actual city error message in string
	 *  @since 13-05-2023
	 */
	public String getCityErrorMsg() {
		String actCityErrorMsg = baseGetText(getErrorMsgCity());
		return actCityErrorMsg;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the checkin error message
	 *  @return this method returns actual checkin error message in string
	 *  @since 13-05-2023
	 */
	public String getCheckInErrorMsg() {
		String actCheckInErrorMsg = baseGetText(getErrorMsgCheckIn());
		return actCheckInErrorMsg;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the checkout error message
	 *  @return this method returns actual checkout error message in string
	 *  @since 13-05-2023
	 */
	public String getCheckOutErrorMsg() {
		String actCheckOutErrorMsg = baseGetText(getErrorMsgCheckOut());
		return actCheckOutErrorMsg;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the number of room error message
	 *  @return this method returns actual number of room error message in string
	 *  @since 13-05-2023
	 */
	public String getNoOfRoomErrorMsg() {
		String actNoOfRoomErrorMsg = baseGetText(getErrorMsgNoOfRoom());
		return actNoOfRoomErrorMsg;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the number of adults error message
	 *  @return this method returns actual number of adults error message in string
	 *  @since 13-05-2023
	 */
	public String getNoOfAdultsErrorMsg() {
		String actNoOfAdultsErrorMsg = baseGetText(getErrorMsgNoOfAdults());
		return actNoOfAdultsErrorMsg;
	}

	public void bookHotelPortal() {
		baseClickBtn(getBookingHotelPortal());
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to select the multiple roomtype and single roomtype using if else
	 *  @param roomType is passed as string 
	 *  @since 13-05-2023
	 */
	public void selectRoomType(String roomType) {
		boolean b = roomType.contains("/");
		if(b) {
			String[] splitted = roomType.split("/");
			for (String v : splitted) {

				baseSelectBoxVisibleText(getDdnRoomType(), v);
			}
		} else {
			baseSelectBoxVisibleText(getDdnRoomType(), roomType);
		}
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to fill the details in explore page using select 
	 *  @param String stateName, String cityName, String roomType, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult, String noOfChildren
	 *  @since 13-05-2023
	 */
	public void exploreHotel(String stateName, String cityName, String roomType, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult, String noOfChildren) {
		bookHotelPortal();
		baseSelectBoxVisibleText(getDdnState(), stateName);
		baseSelectBoxVisibleText(getDdnCity(), cityName);
		selectRoomType(roomType);
		baseDateTypeUsingJavascript(getDdnCheckIn(), checkInDate);
		baseDateTypeUsingJavascript(getDdnCheckOut(), checkOutDate);
		baseSelectBoxVisibleText(getDdnNoOfRoom(), noOfRoom);
		baseSelectBoxVisibleText(getDdnNoOfAdults(), noOfAdult);
		baseType(getDdnNoOfChildren(),noOfChildren );
		baseSwitchToFrame(getIframe());
		baseClickBtn(getBtnSearch());
	}


	/**
	 *  @author Logakarthick
	 *  @see this method is used to fill the mandatory details in explore page using select 
	 *  @param String stateName, String cityName, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult
	 *  @since 13-05-2023
	 */
	public void exploreHotel(String stateName, String cityName, String checkInDate, String checkOutDate, String noOfRoom, String noOfAdult ) {
		bookHotelPortal();
		baseSelectBoxVisibleText(getDdnState(), stateName);
		baseSelectBoxVisibleText(getDdnCity(), cityName);
		baseDateTypeUsingJavascript(getDdnCheckIn(), checkInDate);
		baseDateTypeUsingJavascript(getDdnCheckOut(), checkOutDate);
		baseSelectBoxVisibleText(getDdnNoOfRoom(), noOfRoom);
		baseSelectBoxVisibleText(getDdnNoOfAdults(), noOfAdult);
		baseSwitchToFrame(getIframe());
		baseClickBtn(getBtnSearch());
	}


	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the search button
	 */
	public void clickSearchBtn() {
		bookHotelPortal();
		baseSwitchToFrame(getIframe());
		baseClickBtn(getBtnSearch());
		baseSwitchToDefaultContent();
	}




}
