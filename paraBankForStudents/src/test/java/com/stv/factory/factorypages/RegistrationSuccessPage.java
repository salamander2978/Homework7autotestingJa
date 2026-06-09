package com.stv.factory.factorypages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationSuccessPage extends FactoryPage {

    @FindBy(css = "#rightPanel h1.title")
    private WebElement welcomeTitle;

    @FindBy(css = "#rightPanel p")
    private WebElement confirmationMessage;

    public String getWelcomeTitle() {
        return waitVisible(welcomeTitle).getText().trim();
    }

    public String getConfirmationMessage() {
        return waitVisible(confirmationMessage).getText().trim();
    }
}
