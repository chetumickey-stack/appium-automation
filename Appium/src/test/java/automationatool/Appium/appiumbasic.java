package automationatool.Appium;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class appiumbasic {
	
	@Test
	public appiumbasic() throws MalformedURLException
	{
		UiAutomator2Options options= new UiAutomator2Options();
		options.setDeviceName("");
		options.setApp("C:\\Users\\dhatc\\eclipse-workspace\\Appium\\resource\\ApiDemos-debug.apk");
		
	AndroidDriver driver=new AndroidDriver(new URI("http://0.0.0.0:4723").toURL(), options);
	driver.quit();
	}

}
