package com.qa.openkart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.openkart.base.BaseTest;

public class LoginPageTest extends BaseTest {

	@Test
	public void LoginPageTitleTest() {
		String actTitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(actTitle, "Account Login");
	}

	@Test
	public void LoginPageUrlTest() {
		String actUrl = loginPage.getLoginPageUrl();
		Assert.assertTrue(actUrl.contains("route=account/login"));
	}

	@Test(priority = Short.MAX_VALUE)
	public void LoginTest() throws InterruptedException {
		String actTitle = loginPage.doLogin("testr@test.com", "Passport1");
		Assert.assertEquals(actTitle, "My Account");
	}
}
