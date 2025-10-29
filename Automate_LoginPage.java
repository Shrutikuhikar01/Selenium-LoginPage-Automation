package com.MockSelenium;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Automate_LoginPage {
	WebDriver driver;
	Logger log = LogManager.getLogger(Automate_LoginPage.class);

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		log.info("Browser get opened successfully");
	}

	@AfterMethod
	void teardown() {
		driver.quit();
		log.info("Browser get closed successfully");

	}

	@Test
	void LoginPage() {

		WebElement usernamefield = driver.findElement(By.id("username"));
		usernamefield.sendKeys("student");
		log.info("Username entered successfully");
		String actualtxt = usernamefield.getAttribute("value");
		Assert.assertEquals(actualtxt, "student");

		WebElement passwordfield = driver.findElement(By.id("password"));
		passwordfield.sendKeys("Password123");
		log.info("Password entered successfully");
		String actualtxt2 = passwordfield.getAttribute("value");
		Assert.assertEquals(actualtxt2, "Password123");

		driver.findElement(By.id("submit")).click();
		log.info("Submited successfully");

		driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
		log.info("Logout successfully");

	}

}
