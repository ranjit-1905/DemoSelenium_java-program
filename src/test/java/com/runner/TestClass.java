package com.runner;

import java.io.IOException;

import com.pageObjectManger.PageObjectManager;
import com.resuableclass.BaseClass;

public class TestClass extends BaseClass {

    public static void main(String[] args) throws InterruptedException, IOException {

        launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("browser"));
                  
        launchUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("URL"));
        
        PageObjectManager.getPageObjectManager().getLoginPageManager().getLogin();
        PageObjectManager.getPageObjectManager().getProductSearchPageManager().getProductSearchPage();
        PageObjectManager.getPageObjectManager().getAddressInfo().getaddressBillingPage();
        
        
    }
    
}