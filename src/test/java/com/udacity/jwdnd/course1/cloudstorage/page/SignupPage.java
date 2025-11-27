package com.udacity.jwdnd.course1.cloudstorage.page;

import java.util.Objects;
import java.util.Optional;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udacity.jwdnd.course1.cloudstorage.util.PageGenerationUtil;

public class SignupPage {

    @FindBy(id = "login-anchor")
    private WebElement loginAnchor;

    @FindBy(id = "inputFirstName")
    private WebElement firstnameField;
    @FindBy(id = "inputLastName")
    private WebElement lastnameField;
    @FindBy(id = "inputUsername")
    private WebElement usernameField;
    @FindBy(id = "inputPassword")
    private WebElement passwordField;

    @FindBy(id = "buttonSignUp")
    private WebElement signupButton;

    @FindBy(id = "success-msg")
    private WebElement successMessageDiv;
    @FindBy(id = "alert-msg")
    private WebElement alertMessageDiv;

    private final WebDriver webDriver;

    public SignupPage(WebDriver webDriver) {
        PageFactory.initElements(webDriver, this);
        this.webDriver = webDriver;
    }

    public Optional<LoginPage> signup(String firstname, String lastname, String username, String password) {
        firstnameField.sendKeys(firstname);
        lastnameField.sendKeys(lastname);
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        signupButton.click();
        var loginBody = PageGenerationUtil.waitForPageElement(webDriver, "login-body");
        return loginBody.isEmpty() ? Optional.empty() : Optional.of(new LoginPage(webDriver));
    }

    public boolean ensureSuccessMessage() {
        return Objects.nonNull(successMessageDiv);
    }

    public boolean ensureAlertMessage() {
        return Objects.nonNull(alertMessageDiv);
    }

    public Optional<LoginPage> returnToLoginPage() {
        var loginBody = PageGenerationUtil.waitForPageElement(webDriver, "login-body");
        return loginBody.isEmpty() ? Optional.empty() : Optional.of(new LoginPage(webDriver));
    }
}
