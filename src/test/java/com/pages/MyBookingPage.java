package com.pages;


import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of my booking  page following POM design pattern
 * @since 13-05-2023
 */
public class MyBookingPage extends BaseClass {
	
	public MyBookingPage() {
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(xpath="//a[contains(text(),'Welcome Logakarthick')]")
	private  WebElement textSuccessLoginMsg;
	
	@FindBy(xpath="//a[text()='My Account']")
	private  WebElement ddnMyAccount;
	
	@FindBy(xpath="//button[text()='My Booking']")
	private  WebElement btnMyBooking;
	

	public WebElement getDdnMyAccount() {
		return ddnMyAccount;
	}

	public WebElement getTxtPrice() {
		return txtPrice;
	}

	@FindBy(xpath="//h4[contains(text(),'Bookings ')]")
	private  WebElement textBooking;
	
	@FindBy(name="search")
	private  WebElement txtOrderSearch;
	
	@FindBy(xpath="(//div[@class='room-code'])[1]")
	private  WebElement textOrderId;
	
	@FindBy(xpath="(//h5)[1]")
	private  WebElement textHotelName;
	
	@FindBy(xpath="(//strong[@class='total-prize'])[1]")
	private  WebElement txtPrice;
	
	@FindBy(xpath="(//button[text()='Edit'])[1]")
	private  WebElement btnEdit;
	
	@FindBy(xpath="(//a[text()='Cancel'])[1]")
	private  WebElement btnCancel;
	
	@FindBy(name="check_in")
	private  WebElement txtEditCheckIn;
	
	@FindBy(xpath="//button[text()='Confirm']")
	private  WebElement btnConfirm;
	
	@FindBy(xpath="//li[@class='alertMsg']")
	private  WebElement textUpdateMsg;
	
	@FindBy(xpath="//li[@class='alertMsg']")
	private  WebElement textCancelMsg;

	public WebElement getTextBooking() {
		return textBooking;
	}

	public WebElement getTxtOrderSearch() {
		return txtOrderSearch;
	}

	public WebElement getTextOrderId() {
		return textOrderId;
	}

	public WebElement getTextHotelName() {
		return textHotelName;
	}

	public WebElement getTextPrice() {
		return txtPrice;
	}

	public WebElement getBtnEdit() {
		return btnEdit;
	}
	
	public WebElement getBtnMyBooking() {
		return btnMyBooking;
	}

	public WebElement getBtnCancel() {
		return btnCancel;
	}

	public WebElement getTxtEditCheckIn() {
		return txtEditCheckIn;
	}

	public WebElement getBtnConfirm() {
		return btnConfirm;
	}

	public WebElement getTextUpdateMsg() {
		return textUpdateMsg;
	}
	
	public WebElement getTextCancelMsg() {
		return textCancelMsg;
	}
	
	public WebElement getTextSuccessLoginMsg() {
		return textSuccessLoginMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to insert the  orderId in  the search box
	 *  @since 13-05-2023
	 */ 
	public void orderIdSearchBox(String orderId) {
		baseType(getTxtOrderSearch(), orderId);
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the booking success message
	 *  @return this return the  actual booking confirmation messaage
	 *  @since 13-05-2023
	 */
	public String getBookingsMsg() {
		String actTextbookingSuccessMsg = baseGetText(getTextBooking());
		return actTextbookingSuccessMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the booked hotel name present in my bookings
	 *  @return this return the  actual booked hotel name
	 *  @since 13-05-2023
	 */
	public String getMyBookingHotelName() {
		
		String actMyBookingsHotelName;
		try {
			actMyBookingsHotelName = baseGetText(getTextHotelName());
		} catch (StaleElementReferenceException e) {
			actMyBookingsHotelName = baseGetText(getTextHotelName());
		}
		return actMyBookingsHotelName;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the booked hotel orderid present in my bookings
	 *  @return this return the  actual booked hotel orderid
	 *  @since 13-05-2023
	 */
	public String getMyBookingOrderId() {
		String myBookingOrderId = baseGetText(getTextOrderId());
		String actMyBookingOrderId = myBookingOrderId.replaceAll("[#]", "");
		return actMyBookingOrderId;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the updated hotel success message
	 *  @return this return the actual updated success message
	 *  @since 13-05-2023
	 */
	public String getUpdatedMsg() {
		String actUpdatedbookingSuccessMsg = baseGetText(getTextUpdateMsg());
		return actUpdatedbookingSuccessMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the cancelled hotel success message
	 *  @return this return the actual cancelled success message
	 *  @since 13-05-2023
	 */
	public String getCancelMsg() {
		String actCancelbookingSuccessMsg = baseGetText(getTextCancelMsg());
		return actCancelbookingSuccessMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the cancel button
	 *  @since 13-05-2023
	 */
	public void clickCancelBtn() {
		try {
			baseClickBtn(getBtnCancel());
		} catch (StaleElementReferenceException e) {
			baseClickBtn(getBtnCancel());
		}
		baseSimpleAlert();
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the confirm button
	 *  @since 13-05-2023
	 */
	public void clickConfirmBtn() {
		baseClickBtn(getBtnConfirm());
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the edit button
	 *  @since 13-05-2023
	 */
	public void clickEditBtn() {
		
		try {
			baseClickBtn(getBtnEdit());
		} catch (StaleElementReferenceException e) {
		baseClickBtn(getBtnEdit());
		}
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the price of booked hotel in my bookings
	 *  @return this return String of booked hotel price
	 *  @since 13-05-2023
	 */
	public String myBookingHotelPrice() {
		String myBookingHotelPrice = baseGetText(getTextPrice());
		String actMyBookingHotelPrice = myBookingHotelPrice.replaceAll("[ Rs,]", "");
		return actMyBookingHotelPrice;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to enter the date in checkin element using javascript 
	 *  @since 13-05-2023
	 */
	public void editDateCheckIn(String editCheckInDate) {
		baseDateTypeUsingJavascript(getTxtEditCheckIn(), editCheckInDate);
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to navigate to my booking page from explore hotel page
	 *  @since 13-05-2023
	 */
	public void navigatingToMybookingFromExploreHotel() {
		baseClickBtn(getTextSuccessLoginMsg());
		baseClickBtn(getDdnMyAccount());

	}
	

	/**
	 * @author Logakarthick
	 * @see this method is used to click MyBooking button
	 * @since 13-05-2023
	 */
	public void clickMyBookingBtn() {
		baseClickBtn(getBtnMyBooking());
	}

}
