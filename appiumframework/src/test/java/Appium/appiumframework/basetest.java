package Appium.appiumframework;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.Appium.appiumframework.pageobjectfactory.FormPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class basetest {
	public AppiumDriverLocalService service;
	public AndroidDriver driver;
	public FormPage formpage;
	@BeforeClass
	public void appiumconfiguration() throws MalformedURLException, URISyntaxException, InterruptedException
	{
		 service = new io.appium.java_client.service.local.AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\dhatc\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start();
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Pixel 8 API 36");
		options.setChromedriverExecutable("C:\\Users\\dhatc\\chromedriver-win64");
		//options.setApp("C:\\Users\\dhatc\\eclipse-workspace\\automationtest\\Resource\\ApiDemos-debug.apk");
		options.setApp("C:\\Users\\dhatc\\eclipse-workspace\\automationtest\\Resource\\General-Store.apk");
		FormPage formpage = new FormPage(driver);
		 driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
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
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
		service.stop();
	}

}
