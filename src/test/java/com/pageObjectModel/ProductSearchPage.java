package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.ProductSelectPageElements;
import com.resuableclass.BaseClass;

public class ProductSearchPage extends BaseClass implements ProductSelectPageElements {
	
	
	    @FindBy(xpath = laptop_xpath)
	    private WebElement laptop;

	    @FindBy(xpath = sony_xpath)
	    private WebElement sony_click;

	    @FindBy(xpath = addtocart_xpath)
	    private WebElement addToCart;
	    
	    @FindBy(xpath = Cartbutton_xpath)
	    private WebElement Cartbutton;
	    
	    
	    @FindBy(xpath = Placeorder_xpath)
	    private WebElement Placeorder;

	    public ProductSearchPage() {
	        PageFactory.initElements(driver, this);
	    }

	    public void getProductSearchPage() throws InterruptedException {

	        elementClick(laptop);
	        elementClick(sony_click);

	        explicitWait(addToCart, 10, "Visible", null);
            takeScreenShots();
	        elementClick(addToCart);
	        implicitWait(2);
	        acceptAlert();
	        implicitWait(2);
	        elementClick(Cartbutton);
	        explicitWait(Placeorder, 30);
	        elementClick(Placeorder);

	    }

	}