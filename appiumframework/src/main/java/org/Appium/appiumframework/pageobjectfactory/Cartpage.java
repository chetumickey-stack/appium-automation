package org.Appium.appiumframework.pageobjectfactory;

import java.util.List;

import org.Appium.appiumframework.utlis.Androidgestureactions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Cartpage extends Androidgestureactions{
	
	AndroidDriver driver;
	public Cartpage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
}

	
