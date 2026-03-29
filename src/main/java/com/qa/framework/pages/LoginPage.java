package com.qa.framework.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    private String username = "#username";
    private String password = "#password";
    private String loginBtn = "#loginBtn";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String user, String pass) {
        page.fill(username, user);
        page.fill(password, pass);
        page.click(loginBtn);
    }
}