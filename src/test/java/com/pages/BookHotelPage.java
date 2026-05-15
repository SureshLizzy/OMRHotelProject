package com.pages;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of book hotel page following POM design pattern
 * @since 13-05-2023
 */
public class BookHotelPage extends BaseClass {
	
	public BookHotelPage() {
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(id="own")
	private  WebElement rdoMyself;
	
	@FindBy(id="user_title")
	private  WebElement ddnSalutation;
	
	@FindBy(id="first_name")
	private  WebElement txtFirstName;
	
	@FindBy(id="last_name")
	private  WebElement txtLastName;
	
	@FindBy(id="user_phone")
	private  WebElement txtMobileNO;
	
	@FindBy(id="user_email")
	private  WebElement txtEmail;
	
	@FindBy(id="gst")
	private  WebElement chkGst;
	
	@FindBy(id="gst_registration")
	private  WebElement txtGstRegNo;
	
	@FindBy(id="company_name")
	private  WebElement txtCompanyName;
	
	@FindBy(id="company_address")
	private  WebElement txtCompanyAddress;
	
	@FindBy(id="step1next")
	private  WebElement btnNext1;
	
	@FindBy(id="early")
	private  WebElement chkEarlyCheckIn;
	
	@FindBy(id="other_request")
	private  WebElement txtOtherRequest;
	
	@FindBy(xpath="//h2[contains(text(),'Book Hotel')]")
	private  WebElement textBookHotelSuccessMsg;
	
	@FindBy(id="step2next")
	private  WebElement btnNext2;
	
	@FindBy(xpath="//h5[contains(text(),'Debit')]")
	private  WebElement paymentType;
	
	@FindBy(id="payment_type")
	private  WebElement ddnCardType;
	
	@FindBy(id="card_type")
	private  WebElement ddnCardName;
	
	@FindBy(id="card_no")
	private  WebElement txtCardNo;
	
	@FindBy(id="card_name")
	private  WebElement txtCardHolderName;
	
	@FindBy(id="card_month")
	private  WebElement ddnCardMonth;
	
	@FindBy(id="card_year")
	private  WebElement ddnCardYear;
	
	@FindBy(id="cvv")
	private  WebElement txtCvvNo;
	
	@FindBy(id="submitBtn")
	private  WebElement btnSubmit;
	
	@FindBy(id="invalid-booking_for")
	private  WebElement textWhomYouAreBookingErrorMsg;
	
	@FindBy(id="invalid-title")
	private  WebElement textSalutationErrorMsg;
	
	@FindBy(id="invalid-first_name")
	private  WebElement textFirstNameErrorMsg;
	
	@FindBy(id="invalid-last_name")
	private  WebElement textLastNameErrorMsg;
	
	@FindBy(xpath="//div[@id='invalid-phone']")
	private  WebElement textContactNoErrorMsg;
	
	@FindBy(id="invalid-email")
	private  WebElement textEmailErrorMsg;
	
	public WebElement getTextWhomYouAreBookingErrorMsg() {
		return textWhomYouAreBookingErrorMsg;
	}

	public WebElement getTextSalutationErrorMsg() {
		return textSalutationErrorMsg;
	}

	public WebElement getTextFirstNameErrorMsg() {
		return textFirstNameErrorMsg;
	}

	public WebElement getTextLastNameErrorMsg() {
		return textLastNameErrorMsg;
	}

	public WebElement getTextContactNoErrorMsg() {
		return textContactNoErrorMsg;
	}

	public WebElement getTextEmailErrorMsg() {
		return textEmailErrorMsg;
	}
	
	public WebElement getTextBookHotelSuccessMsg() {
		return textBookHotelSuccessMsg;
	}

	public WebElement getRdoMyself() {
		return rdoMyself;
	}

	public WebElement getDdnSalutation() {
		return ddnSalutation;
	}

	public WebElement getTxtFirstName() {
		return txtFirstName;
	}

	public WebElement getTxtLastName() {
		return txtLastName;
	}

	public WebElement getTxtMobileNO() {
		return txtMobileNO;
	}

	public WebElement getTxtEmail() {
		return txtEmail;
	}

	public WebElement getChkGst() {
		return chkGst;
	}

	public WebElement getTxtGstRegNo() {
		return txtGstRegNo;
	}

	public WebElement getTxtCompanyName() {
		return txtCompanyName;
	}

	public WebElement getTxtCompanyAddress() {
		return txtCompanyAddress;
	}

	public WebElement getBtnNext1() {
		return btnNext1;
	}

	public WebElement getChkEarlyCheckIn() {
		return chkEarlyCheckIn;
	}

	public WebElement getTxtOtherRequest() {
		return txtOtherRequest;
	}

	public WebElement getBtnNext2() {
		return btnNext2;
	}

	public WebElement getPaymentType() {
		return paymentType;
	}

	public WebElement getDdnCardType() {
		return ddnCardType;
	}

	public WebElement getDdnCardName() {
		return ddnCardName;
	}

	public WebElement getTxtCardNo() {
		return txtCardNo;
	}

	public WebElement getTxtCardHolderName() {
		return txtCardHolderName;
	}

	public WebElement getDdnCardMonth() {
		return ddnCardMonth;
	}

	public WebElement getDdnCardYear() {
		return ddnCardYear;
	}

	public WebElement getTxtCvvNo() {
		return txtCvvNo;
	}

	public WebElement getBtnSubmit() {
		return btnSubmit;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the name of hotelname and price and store it which is present is select hotel page
	 *  @since 13-05-2023
	 */
	public String getBookHotelMsg() {
		String actBookHotelMsg = baseGetText(getTextBookHotelSuccessMsg());
		return actBookHotelMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to add the guest details
	 *  @param String selectSalutation,String firstName,String lastName,String mobileNumber,String email
	 *  @since 13-05-2023
	 */
	public void addGuestdetails(String selectSalutation,String firstName,String lastName,String mobileNumber,String email ) {
		baseClickBtn(getRdoMyself());
		baseSelectBoxVisibleText(getDdnSalutation(), selectSalutation);
		baseType(getTxtFirstName(), firstName);
		baseType(getTxtLastName(), lastName);
		baseType(getTxtMobileNO(), mobileNumber);
		baseType(getTxtEmail(), email);
		
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to add the GST details
	 *  @param String gstRegNo,String gstRegName,String gstRegAddress
	 *  @since 13-05-2023
	 */
	public void addGstdetails(String gstRegNo,String gstRegName,String gstRegAddress ) {
		baseClickBtn(getChkGst());
		baseType(getTxtGstRegNo(), gstRegNo);
		baseType(getTxtCompanyName(), gstRegName);
		baseType(getTxtCompanyAddress(), gstRegAddress);
		baseClickBtn(getBtnNext1());
		}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used click the next button without adding any guest details
	 *  @since 13-05-2023
	 */
	public void clickWithOutAddingGuestDetails() {
		baseClickBtn(getBtnNext1());
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used add the special request of the guest
	 *  @since 13-05-2023
	 */
	public void addSpecialRequest(String request) {
		
		baseJavacriptClickBtn(getChkEarlyCheckIn());
		baseType(getTxtOtherRequest(), request);
		
		
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used add the payment details either using credit card or debit card using switch 
	 *  @param String cardType and cucumber datatable
	 *  @since 13-05-2023
	 */
	public void addPayment(String cardType,io.cucumber.datatable.DataTable dataTable) {
		baseJavacriptClickBtn(getPaymentType());
		baseSelectBoxVisibleText(getDdnCardType(), cardType);
		
		switch (cardType) {
		case "Debit Card":
			List<Map<String, String>> emp = dataTable.asMaps();
			 Map<String, String> map = emp.get(0);
			 String debitCardName = map.get("cardName").substring(6);
			 String debitCardNo = map.get("cardNumber");
			 String debitNameholderName = map.get("nameOnCard");
			 String debitCardMonth = map.get("month");
			 String debitCardYear = map.get("year");
			 String debitCardCvv = map.get("cvv");
			baseSelectBoxVisibleText(getDdnCardName(), debitCardName);
			baseType(getTxtCardNo(), debitCardNo);
			baseType(getTxtCardHolderName(), debitNameholderName);
			baseSelectBoxVisibleText(getDdnCardMonth(), debitCardMonth );
			baseSelectBoxVisibleText(getDdnCardYear(), debitCardYear);
			baseType(getTxtCvvNo(), debitCardCvv);
			clkSubmitBtn();
			
			break;

		case "Credit Card":
			List<Map<String, String>> emp1 = dataTable.asMaps();
			if(emp1.size()>4) {
			Map<String, String> creditMap = emp1.get(4);
			String creditCardName = creditMap.get("cardName").substring(7);
			String creditCardNo = creditMap.get("cardNumber");
			 String creditNameholderName = creditMap.get("nameOnCard");
			 String creditCardMonth = creditMap.get("month");
			 String creditCardYear = creditMap.get("year");
			 String creditCardCvv = creditMap.get("cvv");
			baseSelectBoxVisibleText(getDdnCardName(), creditCardName);
			baseType(getTxtCardNo(), creditCardNo);
			baseType(getTxtCardHolderName(), creditNameholderName);
			baseSelectBoxVisibleText(getDdnCardMonth(), creditCardMonth );
			baseSelectBoxVisibleText(getDdnCardYear(), creditCardYear);
			baseType(getTxtCvvNo(), creditCardCvv);
			clkSubmitBtn();
			}else {
				Map<String, String> creditMap = emp1.get(0);
				String creditCardName = creditMap.get("cardName").substring(7);
				String creditCardNo = creditMap.get("cardNumber");
				 String creditNameholderName = creditMap.get("nameOnCard");
				 String creditCardMonth = creditMap.get("month");
				 String creditCardYear = creditMap.get("year");
				 String creditCardCvv = creditMap.get("cvv");
				baseSelectBoxVisibleText(getDdnCardName(), creditCardName);
				baseType(getTxtCardNo(), creditCardNo);
				baseType(getTxtCardHolderName(), creditNameholderName);
				baseSelectBoxVisibleText(getDdnCardMonth(), creditCardMonth );
				baseSelectBoxVisibleText(getDdnCardYear(), creditCardYear);
				baseType(getTxtCvvNo(), creditCardCvv);
				clkSubmitBtn();
				
			}
			break;
		}
		
	}
	
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get for whom booking error message
	 *  @return this method returns actual error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgWhomYouAreBooking() {
		String actTextWhomYouAreBookingErrorMsg = baseGetText(getTextWhomYouAreBookingErrorMsg());
		return actTextWhomYouAreBookingErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get salutataion error message
	 *  @return this method returns actual salutation error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgSalutation() {
		String actTextSalutationErrorMsg = baseGetText(getTextSalutationErrorMsg());
		return actTextSalutationErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get firstname error message
	 *  @return this method returns actual firstname error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgFirstName() {
		String actTextFirstNameErrorMsg = baseGetText(getTextFirstNameErrorMsg());
		return actTextFirstNameErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get lastname error message
	 *  @return this method returns actual lastname error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgLastName() {
		String actTextLastNameErrorMsg = baseGetText(getTextLastNameErrorMsg());
		return actTextLastNameErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get contact details error message
	 *  @return this method returns actual contact details error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgContactNo() {
		String actTextContactNoErrorMsg = baseGetText(getTextContactNoErrorMsg());
		return actTextContactNoErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get email error message
	 *  @return this method returns actual email error message in string
	 *  @since 13-05-2023
	 */
	public String getTextErrorMsgEmail() {
		String actTextEmailErrorMsg = baseGetText(getTextEmailErrorMsg());
		return actTextEmailErrorMsg;
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to click submit button
	 *  @since 13-05-2023
	 */
	public void clkSubmitBtn() {
		baseClickBtn(getBtnSubmit());
	}
}
