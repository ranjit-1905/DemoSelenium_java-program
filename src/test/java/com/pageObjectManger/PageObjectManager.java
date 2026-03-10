package com.pageObjectManger;

import com.pageObjectModel.AddressInfoPageModel;
import com.pageObjectModel.LoginPageModel;
import com.pageObjectModel.ProductSearchPage;
import com.utility.FileReader;


public class PageObjectManager {
	
	private  static PageObjectManager manager;
	private AddressInfoPageModel  logout;
	private FileReader reader;
	private LoginPageModel login;
	private ProductSearchPage product;

	
	private PageObjectManager() {
		
	}

    public static PageObjectManager getPageObjectManager() {
        if (manager == null) {
        	manager = new PageObjectManager();
        }
        return manager;
    }

    public LoginPageModel getLoginPageManager() {
        if (login == null) {
            login = new LoginPageModel();
        }
        return login;
    }
    public ProductSearchPage getProductSearchPageManager() {
        if (product == null) {
        	product = new ProductSearchPage();
        }
        return product;
    }
    
    public AddressInfoPageModel getAddressInfo() {
        if (logout == null) {
        	logout = new AddressInfoPageModel();
        }
        return logout;
    }

    public FileReader getFileReaderManager() {
        if (reader == null) {
        	reader = new FileReader();
        }
        return reader;
    }
    
}
   
