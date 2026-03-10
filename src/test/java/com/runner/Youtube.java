package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.resuableclass.BaseClass;
import com.utility.ReadExcelData;

public class Youtube extends BaseClass {

	public static void main(String[] args) throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.youtube.com/");
		String search = ReadExcelData.getparticularcellDataAfter(6, 0);
		WebElement Search = driver.findElement(By.xpath("//input[@name='search_query']"));
		Search.sendKeys(search);

		WebElement button = driver.findElement(By.xpath("//button[@title='Search']"));
		button.click();

		quit();
		
		

		
		

	}

}
