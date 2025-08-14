package Appium.automationtest;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.pagefactory.bys.builder.AppiumByBuilder;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Appiumbasic extends basetest{
	
	@Test
	public void basic() throws MalformedURLException, URISyntaxException 
	
	{		
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
		String alert=driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alert, "WiFi settings");
		driver.findElement(By.className("android.widget.EditText")).sendKeys("Varunika");
		driver.findElement(By.id("android:id/button1")).click();
		
		
	}

	

}
