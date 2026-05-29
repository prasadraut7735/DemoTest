package com.qa.openkart.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;

	private By email = By.id("input-email");
	private By pwd = By.id("input-password");
	private By loginBtn = By.cssSelector("input.btn-primary");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getLoginPageTitle() {
		String title = driver.getTitle();
		System.out.println("Login Page title is: " + title);
		return title;
	}

	public String getLoginPageUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Login page Url is: " + url);
		return url;
	}

	public String doLogin(String username, String password) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		driver.findElement(email).sendKeys(username);
		driver.findElement(pwd).sendKeys(password);
		driver.findElement(loginBtn).click();
		Thread.sleep(3000);
		String title = driver.getTitle();
		wait.until(ExpectedConditions.titleIs(title));

		System.out.println("Account page title is: " + title);
		return title;
	}
}
