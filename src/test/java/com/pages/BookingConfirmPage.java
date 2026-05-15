package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of bookingConfirmation page fallowing POM design pattern
 * @since 13-05-2023
 */
public class BookingConfirmPage extends BaseClass {

	public BookingConfirmPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//div[@class='seccess-box text-center']//h2")
	private  WebElement txtBookingConfim;

	@FindBy(xpath="(//strong)[2]")
	private  WebElement txtBookedHotel;

	@FindBy(xpath="//h2[@name='booking-code']/child::strong")
	private  WebElement txtBookedHotelOrderId;



	public WebElement getTxtBookedHotelOrderId() {
		return txtBookedHotelOrderId;
	}

	public WebElement getTxtBookingConfim() {
		return txtBookingConfim;
	}

	public WebElement getTxtBookedHotel() {
		return txtBookedHotel;
	}



	/**
	 * @author Logakarthick
	 * @see this method is used to get the booking confirmation message
	 * @returns String actual confirmation message
	 * @since 13-05-2023
	 */
	public String getBookingConfirmMsg() {
		String orderIdAndConfirmationMsg = baseGetText(getTxtBookingConfim());
		String[] split = orderIdAndConfirmationMsg.split(" ");
		String actConfirmationMsg=split[1]+" "+split[2]+" "+split[3];
		return actConfirmationMsg;
	}

	/**
	 * @author Logakarthick
	 * @see this variable is used to save the orderid as String
	 * @since 13-05-2023
	 */
	public static String orderId;

	/**
	 * @author Logakarthick
	 * @return 
	 * @see this method is used to get the booking confirmation message
	 * @returns String actual confirmation message
	 * @since 13-05-2023
	 */
	public String getBookingOrderId() {
		String orderIdWithSymbol = baseGetText(getTxtBookedHotelOrderId());
		
		orderId = orderIdWithSymbol.replace("#", "");
		System.out.println(orderId);
		return orderId;
	}


	/**
	 * @author Logakarthick
	 * @see this method is used to get the booked hotel Name
	 * @returns this method returns String of hotelName
	 * @since 13-05-2023
	 */
	public String bookedHotelName() {
		String hotelName = baseGetText(getTxtBookedHotel());
		return hotelName;
	}
}
