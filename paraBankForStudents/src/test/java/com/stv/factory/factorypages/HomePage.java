package com.stv.factory.factorypages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.How;

public class HomePage extends FactoryPage {

    @FindBy(how = How.NAME, using = "username")
    private WebElement usernameInput;

    @FindBy(how = How.NAME, using = "password")
    private WebElement passwordInput;

    @FindBy(css = "input[value='Log In']")
    private WebElement loginButton;

    @FindBys({
            @FindBy(id = "loginPanel"),
            @FindBy(linkText = "Register")
    })
    private WebElement registerLink;

    @FindBys({
            @FindBy(id = "loginPanel"),
            @FindBy(linkText = "Forgot login info?")
    })
    private WebElement forgotLoginInfoLink;

    @FindBy(css = "#leftPanel h2")
    private WebElement leftPanelHeading;

    public AccountsOverviewPage loginAs(String username, String password) {
        safeType(usernameInput, username);
        safeType(passwordInput, password);
        safeClick(loginButton);
        return new AccountsOverviewPage();
    }

    public RegisterPage openRegisterPage() {
        safeClick(registerLink);
        return new RegisterPage();
    }

    public ForgotLoginInfoPage openForgotLoginInfoPage() {
        safeClick(forgotLoginInfoLink);
        return new ForgotLoginInfoPage();
    }

    public void submitEmptyLogin() {
        safeType(usernameInput, "");
        safeType(passwordInput, "");
        safeClick(loginButton);
    }

    public boolean isLoaded() {
        return waitVisible(leftPanelHeading).isDisplayed();
    }
}
