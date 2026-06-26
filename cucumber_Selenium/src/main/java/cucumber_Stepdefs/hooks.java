package cucumber_Stepdefs;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;

import cucumber_Page.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks extends BaseClass{
	
	private BaseClass base;
	
	public hooks(BaseClass base) {
		this.base = base;
	}

	@Before
	public void initDriver() {
		System.out.println("Open browser");
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium\\Webdrivers\\chromedriverV_90_44.exe");
		base.driver = new ChromeDriver();
		base.driver.manage().window().maximize();
		base.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}

	@After
	public void teardown() {
		System.out.println("Close browser");
		base.driver.quit();
	}
}
