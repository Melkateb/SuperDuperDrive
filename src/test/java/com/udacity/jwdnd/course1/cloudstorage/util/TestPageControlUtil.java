package com.udacity.jwdnd.course1.cloudstorage.util;

import org.openqa.selenium.WebDriver;
import org.opentest4j.TestAbortedException;

import com.udacity.jwdnd.course1.cloudstorage.page.HomePage;
import com.udacity.jwdnd.course1.cloudstorage.page.LoginPage;

public class TestPageControlUtil {

    public static void ensureLoginPage(WebDriver driver, int port) {
        driver.get("http://localhost:" + port + "/login");
        var loginBody = PageGenerationUtil.waitForPageElement(
                driver, "login-body");

        if (loginBody.isPresent())
            return;

        var homeBody = PageGenerationUtil.waitForPageElement(
                driver, "home-body");
        if (homeBody.isPresent()) {
            var homePage = new HomePage(driver);
            var loginPage = homePage.logout();
            if (loginPage.isEmpty()) {
                throw new TestAbortedException("Unable to navigate to the login page");
            }
        }
    }

    public static void createUser(WebDriver driver, int port, String username, String password) {
        ensureLoginPage(driver, port);
        LoginPage loginPage = new LoginPage(driver);
        var signUpPageOpt = loginPage.goToSignup();
        if (signUpPageOpt.isEmpty()) {
            throw new IllegalStateException(
                    "Testing cannot proceed because user creation is failing.");
        }
        var signupPage = signUpPageOpt.get();
        signupPage.signup(
                "NF-firstname", "NF-lastname", username, password);
    }

    public static HomePage loginUser(WebDriver driver, String username, String password) {
        var loginPage = new LoginPage(driver);
        var homePageOpt = loginPage.login(username, password);
        if (homePageOpt.isEmpty()) {
            throw new TestAbortedException("Unable to load Home Page");
        }
        return homePageOpt.get();
    }
}
