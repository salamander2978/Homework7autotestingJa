package com.stv.factory.factorypages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ForgotLoginInfoPage extends FactoryPage {

    @FindBy(id = "firstName")          private WebElement firstName;
    @FindBy(id = "lastName")           private WebElement lastName;
    @FindBy(id = "address.street")     private WebElement street;
    @FindBy(id = "address.city")       private WebElement city;
    @FindBy(id = "address.state")      private WebElement state;
    @FindBy(id = "address.zipCode")    private WebElement zipCode;
    @FindBy(id = "ssn")                private WebElement ssn;

    @FindBy(css = "input[value='Find My Login Info']")
    private WebElement findLoginInfoButton;

    @FindBy(css = "#rightPanel h1.title")
    private WebElement formTitle;

    @FindBy(css = "#rightPanel")
    private WebElement rightPanel;

    public boolean isOpened() {
        return waitVisible(formTitle).isDisplayed();
    }

    public ForgotLoginInfoPage submitLookup(LookupData data) {
        safeType(firstName, data.firstName);
        safeType(lastName,  data.lastName);
        safeType(street,    data.street);
        safeType(city,      data.city);
        safeType(state,     data.state);
        safeType(zipCode,   data.zipCode);
        safeType(ssn,       data.ssn);
        safeClick(findLoginInfoButton);
        return new ForgotLoginInfoPage();
    }

    public String getMainContentText() {
        return waitVisible(rightPanel).getText().trim();
    }

    public boolean mainContentHasSupportLink() {
        List<WebElement> contactLinks = rightPanel
                .findElements(By.cssSelector("a[href*='contact.htm']"));
        return !contactLinks.isEmpty();
    }

    public boolean mainContentHasNextStepsGuidance() {
        String body = getMainContentText().toLowerCase();
        return body.contains("next step")
                || body.contains("contact")
                || body.contains("support")
                || body.contains("try again")
                || body.contains("did you mean");
    }

    public String getErrorMessage() {
        try {
            return rightPanel.findElement(By.cssSelector("p.error")).getText().trim();
        } catch (NoSuchElementException missing) {
            return "";
        }
    }

    public static final class LookupData {
        public final String firstName;
        public final String lastName;
        public final String street;
        public final String city;
        public final String state;
        public final String zipCode;
        public final String ssn;

        public LookupData(String firstName, String lastName, String street, String city,
                          String state, String zipCode, String ssn) {
            this.firstName = firstName;
            this.lastName  = lastName;
            this.street    = street;
            this.city      = city;
            this.state     = state;
            this.zipCode   = zipCode;
            this.ssn       = ssn;
        }
    }
}
