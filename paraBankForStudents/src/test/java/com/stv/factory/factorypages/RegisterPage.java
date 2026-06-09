package com.stv.factory.factorypages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends FactoryPage {

    @FindBy(id = "customer.firstName")       private WebElement firstName;
    @FindBy(id = "customer.lastName")        private WebElement lastName;
    @FindBy(id = "customer.address.street")  private WebElement street;
    @FindBy(id = "customer.address.city")    private WebElement city;
    @FindBy(id = "customer.address.state")   private WebElement state;
    @FindBy(id = "customer.address.zipCode") private WebElement zipCode;
    @FindBy(id = "customer.phoneNumber")     private WebElement phone;
    @FindBy(id = "customer.ssn")             private WebElement ssn;
    @FindBy(id = "customer.username")        private WebElement username;
    @FindBy(id = "customer.password")        private WebElement password;
    @FindBy(id = "repeatedPassword")         private WebElement repeatPassword;

    @FindBy(css = "input[value='Register']")
    private WebElement registerButton;

    @FindBy(css = "#rightPanel h1.title")
    private WebElement formTitle;

    public boolean isOpened() {
        return waitVisible(formTitle).isDisplayed();
    }

    public RegistrationSuccessPage registerNewCustomer(CustomerData data) {
        safeType(firstName, data.firstName);
        safeType(lastName,  data.lastName);
        safeType(street,    data.street);
        safeType(city,      data.city);
        safeType(state,     data.state);
        safeType(zipCode,   data.zipCode);
        safeType(phone,     data.phone);
        safeType(ssn,       data.ssn);
        safeType(username,  data.username);
        safeType(password,  data.password);
        safeType(repeatPassword, data.password);
        safeClick(registerButton);
        return new RegistrationSuccessPage();
    }

    public static final class CustomerData {
        public final String firstName;
        public final String lastName;
        public final String street;
        public final String city;
        public final String state;
        public final String zipCode;
        public final String phone;
        public final String ssn;
        public final String username;
        public final String password;

        public CustomerData(String firstName, String lastName, String street, String city,
                            String state, String zipCode, String phone, String ssn,
                            String username, String password) {
            this.firstName = firstName;
            this.lastName  = lastName;
            this.street    = street;
            this.city      = city;
            this.state     = state;
            this.zipCode   = zipCode;
            this.phone     = phone;
            this.ssn       = ssn;
            this.username  = username;
            this.password  = password;
        }
    }
}
