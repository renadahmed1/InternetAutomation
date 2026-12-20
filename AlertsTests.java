package com.bua.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlertsTests {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeEach
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	}

	@Test
	public void jsAlertAcceptTest() {
		driver.findElement(By.cssSelector("button[onclick='jsAlert()']")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		assertEquals("I am a JS Alert", alert.getText());
		alert.accept();

		String result = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("result"))
		).getText();
		assertEquals("You successfully clicked an alert", result);
	}

	@Test
	public void jsConfirmDismissTest() {
		driver.findElement(By.cssSelector("button[onclick='jsConfirm()']")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		assertEquals("I am a JS Confirm", alert.getText());
		alert.dismiss();

		String result = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("result"))
		).getText();
		assertEquals("You clicked: Cancel", result);
	}

	@Test
	public void jsPromptSendTextTest() {
		driver.findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys("Mary Test");
		alert.accept();

		String result = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("result"))
		).getText();
		assertEquals("You entered: Mary Test", result);
	}

	@Test
	public void jsPromptDismissTest() {
		driver.findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.dismiss();

		String result = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("result"))
		).getText();
		assertEquals("You entered: null", result);
	}

	@Test
	public void jsPromptEmptyInputTest() {
		driver.findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys("");
		alert.accept();

		String result = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("result"))
		).getText();
		assertEquals("You entered:", result);
	}

	@AfterEach
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}

