package org.Appium.appiumframework.pageobjectfactory;

import org.Appium.appiumframework.utlis.Androidgestureactions;
import org.openqa.selenium.By;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import net.bytebuddy.asm.Advice.Return;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;

import io.appium.java_client.pagefactory.AndroidFindBy;

public class FormPage extends Androidgestureactions{

	
	AndroidDriver driver;
	public FormPage(AndroidDriver driver) throws InterruptedException
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		//Thread.sleep(3000);
	}
	//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Dhaksha");
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement namefield;
	
	//driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement femalefield;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement malefield;
	
	//driver.findElement(By.id("android:id/text1")).click();
	@AndroidFindBy(id="android:id/text1")
	private WebElement countrydropdown;
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement letshopbutton;

	private Object productcatalogue;
	
	public void setNameField(String name)
	{
		namefield.sendKeys(name);
	}
	public void setGenderName(String gender)
	{
		if(gender.contains("Female"))		
			femalefield.click();
		else
			malefield.click();
	}
	
	public void setCountrySelection(String countryname)
	{
		countrydropdown.click();
		scrollToText(countryname);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryname+"']")).click();
	}
		
	public productcatalogue setLetShopbutton()
	{
		 letshopbutton.click();
		 return new productcatalogue(driver);
	}
	
}

