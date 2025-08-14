package org.Appium.appiumframework.utlis;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class Androidgestureactions {
	AndroidDriver driver;
	public Androidgestureactions(AndroidDriver driver)
	{
		
		this.driver=driver;
	}

	public void longPressAction(WebElement ele)
	{
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", 
				((RemoteWebElement) ele).getId(),"duration",2000));
	}
	
	public double getFormatAmount(String amount)
	{
		Double price =Double.parseDouble(amount.substring(1));
		return price;
	}
	public void scrollToText(String text)
	{
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
	}
	
}
