package Appium.automationtest;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class Assigment extends basetest{
	
	@Test
	public void exercise ()
	{
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"App\"]")).click();
		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
		driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
		driver.findElement(By.id("android:id/button2")).click();
		
		//pagescroll
		/*driver.findElement(By.id("io.appium.android.apis:id/two_buttons2ultra")).click();
	//driver.findElement(By.id("android:id/title_template"));
		boolean canScrollMore;
		do {
			 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				    "left", 100, "top", 100, "width", 200, "height", 200,
				    "direction", "down",
				    "percent", 3.0
						));
		}
		while(canScrollMore);*/
	
	
		
		
		 
        driver.findElement(By.id("io.appium.android.apis:id/select_button")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@text='Command three']")).click();
       String list= driver.findElement(By.xpath("//android.widget.TextView[@text='You selected: 2 , Command three']")).getText();
       assertEquals(list,"You selected: 2 , Command three");
       
		
	}

}
