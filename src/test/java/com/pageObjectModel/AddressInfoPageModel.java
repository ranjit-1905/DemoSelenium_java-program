package com.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.AddressInfoPageElement;
import com.resuableclass.BaseClass;
import com.utility.FileReader;

public class AddressInfoPageModel extends BaseClass implements AddressInfoPageElement{
	

	    @FindBy(xpath = name_xpath)
	    private WebElement billingName;

	    @FindBy(xpath = country_xpath)
	    private WebElement billingCountry;

	    @FindBy(xpath = city_xpath)
	    private WebElement billingCity;

	    @FindBy(id = credit_id)
	    private WebElement billingCredit;

	    @FindBy(id = month_id)
	    private WebElement billingMonth;

	    @FindBy(id = year_id)
	    private WebElement billingyear;

	    @FindBy(xpath = purchase_xpath)
	    private WebElement billingPurchase;

	    @FindBy(xpath = okbutton_xpath)
	    private WebElement billingok;
	    
	    @FindBy(xpath = Thanks_xpath)
	    private WebElement Thanks;
	

	    @FindBy(xpath = closeBilling_xpath)
	    private WebElement closeBilling;

	    @FindBy(id = logout_id)
	    private WebElement logout;

	    public AddressInfoPageModel() {
	        PageFactory.initElements(driver, this);
	    }
	    FileReader reader = new FileReader();
	    
	    public void getaddressBillingPage() throws IOException {

	    	explicitWait(billingName, 3);

	        inputPassing(billingName, reader.getDataproperty("billingName"));

	        inputPassing(billingCountry, reader.getDataproperty("billingCountry"));

	        inputPassing(billingCity, reader.getDataproperty("billingCity"));

	        inputPassing(billingCredit, reader.getDataproperty("billingCredit"));

	        inputPassing(billingMonth, reader.getDataproperty("billingMonth"));

	        inputPassing(billingyear, reader.getDataproperty("billingYear"));

	        elementClick(billingPurchase);
	        
	        getDomText(Thanks);
	        
	        takeScreenShots();

	        elementClick(billingok);

	        elementClick(closeBilling);
            
	        explicitWait(logout, 40);
	     
	        elementClick(logout);
	        
	        takeScreenShots();

	    }

	}


