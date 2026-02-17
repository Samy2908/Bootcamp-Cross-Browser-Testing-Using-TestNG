package com.crossBrowserTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class CrossBrowserTest {
	WebDriver driver;
	String BaseURL = "http://www.login.hiox.com/login?referrer=easycalculation.com";

@Parameter ({"browserName"})
@BeforeTest
public void setUp(String browserName) {
if(browserName.equalsIgnoreCase("chrome")) {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	
} else if(browserName.equalsIgnoreCase("firefox")) {
	driver  = new FirefoxDriver();
	driver.manage().window().maximize();
}
else if(browserName.equalsIgnoreCase("edge")) {
	driver = new EdgeDriver();
	driver.manage().window().maximize();
}
}

	@Test
	public void BrowserTest() {
		driver.get(BaseURL);

		driver.findElement(By.id("log_email")).sendKeys("9899273894");
		driver.findElement(By.id("log_password")).sendKeys("raghu@1235");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
	}
}
