package Appium.appiumframework;


import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.Appium.appiumframework.pageobjectfactory.FormPage;
import org.Appium.appiumframework.pageobjectfactory.productcatalogue;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class ecommerce_tc3 extends basetest {
	
	@Test
	public void fillform() throws InterruptedException {
		formpage = new FormPage(driver);
		formpage.setNameField("Dhaksha");
		formpage.setGenderName("Female");
		Thread.sleep(2000);
		formpage.setCountrySelection("India");
		//Thread.sleep(2000);
		productcatalogue productcatalogue =formpage.setLetShopbutton();
		productcatalogue.addProductsToCart(0);
		productcatalogue.addProductsToCart(0);
		productcatalogue.addToCartPage();
		
		
		//driver.findElement(By.id("android:id/text1")).click();
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"India\"));")).click();
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Dhaksha");
		//driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		//driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();	
		//driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
		//driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
		//driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
		List<WebElement> productsize=driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
		int count=productsize.size();
		double totalsum= 0;
		for(int i=0;i<count;i++)
		{
			String amountstring=productsize.get(i).getText();
			Double price =getFormatAmount(amountstring);
			totalsum = totalsum+price;
		}
		String displaysum =driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
		Double displayformattedsum=getFormatAmount(displaysum);
		Assert.assertEquals(totalsum,displayformattedsum);
		
		WebElement ele=driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
		longPressAction(ele);
		
		String alertpopup=driver.findElement(By.id("com.androidsample.generalstore:id/alertTitle")).getText();
		Assert.assertEquals(alertpopup,"Terms Of Conditions");
		//Assert.assertTrue(true, alertpopup);
		
		driver.findElement(By.id("android:id/button1")).click();
		driver.findElement(By.xpath("//android.widget.CheckBox[@text='Send me e-mails on discounts related to selected products in future']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
		Thread.sleep(6000);
		Set<String> contexts =driver.getContextHandles();
			for (String contextname:contexts) {
				System.out.println(contextname);
			}
			
			driver.context("WEBVIEW_com.androidsample.generalstore");
			driver.findElement(By.name("q")).sendKeys("Dhaksha is learning appium");
			driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
			driver.pressKey(new KeyEvent(AndroidKey.BACK));
			driver.context("NATIVE_APP");
		
		
		
		
	}
}	


