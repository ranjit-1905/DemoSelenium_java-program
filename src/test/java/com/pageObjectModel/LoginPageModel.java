package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.LoginPageElements;
import com.resuableclass.BaseClass;
import com.utility.FileReader;

public class LoginPageModel extends BaseClass implements LoginPageElements {

	@FindBy(id = login_id)
	private WebElement login;

	@FindBy(id = username_id)
	private WebElement user;

	@FindBy(id = password_id)
	private WebElement password;

	@FindBy(xpath = loginBtn_xpath)
	private WebElement loginBtn;

	@FindBy(id = User_id)
	private WebElement Username;

	// constructor
	public LoginPageModel() {
		PageFactory.initElements(driver, this);
	}

	FileReader reader = new FileReader();

	public void getLogin() throws InterruptedException {
		elementClick(login);
		explicitWait(user, 30);
		inputPassing(user, reader.getDataproperty("username"));
		inputPassing(password, reader.getDataproperty("password"));
		implicitWait(20);
		elementClick(loginBtn);
		explicitWait(Username, 30);
		getDomText(Username);
		takeScreenShots();
	}

}