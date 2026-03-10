package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import com.resuableclass.BaseClass;
import com.utility.ReadExcelData;

public class TestExcelClass extends BaseClass{
	
public static void main(String[] args)  {
		
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		
		String username = ReadExcelData.getparticularcellDataAfter(1,0);
		driver.findElement(By.name("email")).sendKeys(username);
		String password = ReadExcelData.getparticularcellDataAfter(1,1);
		driver.findElement(By.name("pass")).sendKeys(password);
		
		
	}

}
