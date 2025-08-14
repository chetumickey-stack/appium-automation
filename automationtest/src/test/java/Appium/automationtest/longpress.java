package Appium.automationtest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.net.MalformedURLException;
//import java.net.URISyntaxException;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.testng.annotations.Test;



import io.appium.java_client.AppiumBy;

public class longpress extends basetest {
	@Test	
public void longpressGesture() throws MalformedURLException, InterruptedException 
{
	driver.findElement(AppiumBy.accessibilityId("Views")).click();
	driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
	driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
	WebElement ele =driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
	longPressAction(ele);
	String menuText= driver.findElement(By.id("android:id/title")).getText();
	assertEquals(menuText, "Sample menu");
	assertTrue(driver.findElement(By.id("android:id/title")).isDisplayed());
	Thread.sleep(2000);
	
			
}

}

		