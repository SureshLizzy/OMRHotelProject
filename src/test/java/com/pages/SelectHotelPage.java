package com.pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of select hotel page following POM design pattern
 * @since 13-05-2023
 */
public class SelectHotelPage extends BaseClass {
	
	public SelectHotelPage() {
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(xpath="//h5[text()='Select Hotel']")
	private  WebElement textSelectHotel;
	
	
	@FindBy(xpath="//label[contains(text(),'Price low to high')]")
	private  WebElement rdoLowToHigh;
	
	@FindBy(xpath="//label[contains(text(),'Price High to low')]")
	private  WebElement rdoHighTolow;
	
	@FindBy(xpath="//a[text()='Continue'][1]")
	private  WebElement btnContinue;
	
	@FindBy(xpath="(//strong)[1]")
	private  WebElement textPrice;
	
	@FindBy(xpath="(//h5)[2]")
	private  WebElement textHotelName;
	
	@FindBy(id="room_type")
	private  WebElement textRoomType;
	
	@FindBy(xpath="//div[@id='hotellist']//div[@class='fliter_box_inner mb-4']//h5")
	private List <WebElement> textAllHotelNames;
	
	@FindBy(xpath="//strong[text()]")
	private List <WebElement> textAllHotelPrices;
	
	
	public List<WebElement> getTextAllHotelPrices() {
		return textAllHotelPrices;
	}

	public List<WebElement> getTextAllHotelNames() {
		return textAllHotelNames;
	}

	public WebElement getRdoLowToHigh() {
		return rdoLowToHigh;
	}

	public WebElement getRdoHighTolow() {
		return rdoHighTolow;
	}

	public WebElement getBtnContinue() {
		return btnContinue;
	}

	public WebElement getTextPrice() {
		return textPrice;
	}

	public WebElement getTextHotelName() {
		return textHotelName;
	}

	public WebElement getTextRoomType() {
		return textRoomType;
	}
	
	public WebElement getTextSelectHotel() {
		return textSelectHotel;
	}
	
	public String getSelectHotelSuccessMsg() {
		String actTextSelectHotel = baseGetText(getTextSelectHotel());
		return actTextSelectHotel;
	}
	
	public String getRoomTypeMsg() {
		String actRoomTypeMsg = baseGetText(getTextRoomType());
		return actRoomTypeMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the name of hotelname and price and store it which is present is select hotel page
	 *  @since 13-05-2023
	 */
	public static String hotelName;
	public static String hotelprice;
	public void selectHotelName() {
		hotelName = baseGetText(getTextHotelName());
		String priceWithSymbol = baseGetText(getTextPrice());
		hotelprice = priceWithSymbol.replaceAll("[ $,]", "");
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the continue button
	 *  @since 13-05-2023
	 */
	public void clickContinueBtn() {
		baseClickBtn(getBtnContinue());
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to accept the booking alert
	 *  @since 13-05-2023
	 */ 
	public void acceptBookingAlert() {
		baseSimpleAlert();
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to dismiss the booking alert
	 *  @since 13-05-2023
	 */ 
	public void dismissBookingAlert() {
		baseDismissSimpleAlert();
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to price low to high radio button
	 *  @since 13-05-2023
	 */ 
	public void clickPriceLowToHigh() {
		baseClickBtn(getRdoLowToHigh());
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to price high to low radio button
	 *  @since 13-05-2023
	 */ 
	public void clickPriceHighToLow() {
		baseClickBtn(getRdoHighTolow());
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to sort and compare the hotel prices with before sort hotel prices low to high
	 *  @returns boolean after comparing sorted price
	 *  @since 13-05-2023
	 */ 
	public boolean sortHotelPriceLowToHigh() {
		
		List<String> allPricesWithSymbol = baseGetListText(getTextAllHotelPrices());
		List<Integer> allPricesBeforeSort = new ArrayList<Integer>();
		for (String replaceSymbol : allPricesWithSymbol) {
			String beforeSortPricelist = replaceSymbol.replaceAll("[ $,]", "");
			allPricesBeforeSort.add(Integer.parseInt(beforeSortPricelist));
		}
		List<Integer> listAfterSortWithOutSymbol = new ArrayList<Integer>(); 
		clickPriceLowToHigh();
		List<String> priceAfterSortWithSymbol = baseGetListText(getTextAllHotelPrices());
		for (String replaceSymbol : priceAfterSortWithSymbol) {
			String priceList = replaceSymbol.replaceAll("[ $,]","");
			listAfterSortWithOutSymbol.add(Integer.parseInt(priceList));
		}
		Collections.sort(allPricesBeforeSort);
		
		boolean b = allPricesBeforeSort.equals(listAfterSortWithOutSymbol);
		return b;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to sort and compare the hotel prices with before sort hotel prices high to low
	 *  @returns boolean after comparing sorted price of hotel 
	 *  @since 13-05-2023
	 */ 
	public boolean sortHotelPriceHighToLow() {
		
		List<String> allPricesWithSymbol = baseGetListText(getTextAllHotelPrices());
		List<Integer> allPricesBeforeSort = new ArrayList<Integer>();
		for (String replaceSymbol : allPricesWithSymbol) {
			String beforeSortPricelist = replaceSymbol.replaceAll("[ $,]","");
			allPricesBeforeSort.add(Integer.parseInt(beforeSortPricelist));
		}
		
		System.out.println(allPricesBeforeSort);
		
		Collections.reverse(allPricesBeforeSort);
		
		List<Integer> listAfterSortWithOutSymbol = new ArrayList<Integer>(); 
		clickPriceHighToLow();
		List<String> priceAfterSortWithSymbol = baseGetListText(getTextAllHotelPrices());
		for (String replaceSymbol : priceAfterSortWithSymbol) {
			String priceList = replaceSymbol.replaceAll("[ $,]","");
			listAfterSortWithOutSymbol.add(Integer.parseInt(priceList));
		}
		System.out.println(listAfterSortWithOutSymbol);
		
		//Collections.reverse(allPricesBeforeSort);
		System.out.println(allPricesBeforeSort);
		
		boolean b = allPricesBeforeSort.equals(listAfterSortWithOutSymbol);
		return b;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to verify the hotel name end with the selected roomtype filter
	 *  @returns boolean after checking the roomtype
	 *  @since 13-05-2023
	 */ 
	public boolean VerifyHotelNameEndsWithRoomType(String roomType) {
		
		List<String> hotelNames = baseGetListText(getTextAllHotelNames());
		boolean[] hotelRoomType = new boolean[hotelNames.size()];
		for (int i=0;i<hotelNames.size();i++) {
		 hotelRoomType[i] = hotelNames.contains(roomType);	
		}
		List<boolean[]> hotelNameEndsWith = Arrays.asList(hotelRoomType);
		boolean b = hotelNameEndsWith.contains(false);
		return b;
	}
}
