package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

/**
 * @author Logakarthick
 * @see purpose of this class is to capture locators of login  page following POM design pattern
 * @since 13-05-2023
 */
public class LoginPage extends BaseClass {
	
	public LoginPage () {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="email")
	private WebElement txtUserName;
	
	


	@FindBy(id="pass")
	private WebElement txtPassword;
	
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement btnLogIn;
	
	
	@FindBy(id="errorMessage")
	private WebElement errorMsgLogin;
	
	public WebElement getTxtPassword() {
		return txtPassword;
	}
	
	public WebElement getBtnLogIn() {
		return btnLogIn;
	}

	public WebElement getTxtUserName() {
		return txtUserName;
	}
	
	public WebElement getErrorMsgLogin() {
		return errorMsgLogin;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to pass the userName and password and click login button
	 *  @param String username and String password
	 *  @since 13-05-2023
	 */
	public void login(String userName,String password) {
		baseType(getTxtUserName(),userName );
		baseType(getTxtPassword(),password );
		baseClickBtn(getBtnLogIn());
		
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to pass the userName and password and login using enter key
	 *  @param String username and String password
	 *  @since 13-05-2023
	 */
	public void loginWithEnterKey(String userName,String password) {
		baseType(getTxtUserName(),userName );
		baseType(getTxtPassword(),password );
		baseEnterKey();	
		
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the login error messsage
	 *  @return this return actual login error message
	 *  @since 13-05-2023
	 */
	public String getLoginErrorMsg() {
		String actErrorMsgLogin = baseGetText(getErrorMsgLogin());
		return actErrorMsgLogin;
	}

}
