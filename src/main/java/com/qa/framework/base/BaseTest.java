package com.qa.framework.base;

import com.qa.framework.factory.PlaywrightFactory;
import com.qa.framework.utils.ConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;


public class BaseTest {

    protected Page page;

    @BeforeMethod
    public void setup() {
        page = PlaywrightFactory.initBrowser(ConfigReader.get("browser"));
        page.navigate(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        PlaywrightFactory.tearDown();
    }
}