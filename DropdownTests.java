package com.bua.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DropdownTests {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeEach
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/dropdown");
	}

	@Test
	public void defaultOptionTest() {
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
		Select select = new Select(dropdown);
		assertEquals("Please select an option", select.getFirstSelectedOption().getText());
	}

	@Test
	public void selectOption1Test() {
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
		Select select = new Select(dropdown);
		select.selectByValue("1");
		assertEquals("Option 1", select.getFirstSelectedOption().getText());
	}

	@Test
	public void selectOption2Test() {
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Option 2");
		assertEquals("Option 2", select.getFirstSelectedOption().getText());
	}

	@AfterEach
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}


