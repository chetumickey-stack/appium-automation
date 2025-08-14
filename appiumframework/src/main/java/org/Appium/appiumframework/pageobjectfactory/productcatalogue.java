package org.Appium.appiumframework.pageobjectfactory;

import java.util.List;

import org.Appium.appiumframework.utlis.Androidgestureactions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class productcatalogue extends Androidgestureactions{
	
	AndroidDriver driver;
	public productcatalogue(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	//driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	public List<WebElement> product1;
	
	//driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click()
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	public List<WebElement> product2;
	
	public void addProductsToCart(int index)
	{
		product1.get(index).click();
		product2.get(index).click();
	}
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	public WebElement addcartbutton;
    
    public Cartpage addToCartPage()
    {
    	addcartbutton.click();
    	return new Cartpage(driver);
    }
}
