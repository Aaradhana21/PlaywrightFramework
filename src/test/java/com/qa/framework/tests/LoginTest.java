package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import com.qa.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("demo", "demo123");

        Assert.assertTrue(page.title().contains("Dashboard"));
    }
}
