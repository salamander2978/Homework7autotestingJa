package com.stv.factorytests;

import com.stv.design.designtests.BasicTest;
import com.stv.factory.factorypages.HomePage;
import com.stv.factory.factorypages.RegisterPage;
import com.stv.factory.factorypages.RegisterPage.CustomerData;
import com.stv.factory.factorypages.RegistrationSuccessPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterNewUserTest extends BasicTest {

    @Test(description = "New customer can register and is logged in afterwards")
    public void newCustomerCanRegister() {
        String uniqueSuffix = Long.toString(System.currentTimeMillis());
        String username = "stv_user_" + uniqueSuffix;

        CustomerData data = new CustomerData(
                "Salamander",
                "Tester",
                "1 Test Way",
                "Springfield",
                "IL",
                "62704",
                "555-0100",
                "123-45-" + uniqueSuffix.substring(uniqueSuffix.length() - 4),
                username,
                "Passw0rd!");

        HomePage home = new HomePage();
        RegisterPage register = home.openRegisterPage();
        Assert.assertTrue(register.isOpened(), "Registration form did not open");

        RegistrationSuccessPage success = register.registerNewCustomer(data);

        Assert.assertTrue(success.getWelcomeTitle().toLowerCase().contains("welcome"),
                "Welcome title is missing after registration");
        Assert.assertTrue(
                success.getConfirmationMessage().toLowerCase()
                        .contains("your account was created successfully"),
                "Confirmation message did not match Parabank's expected text");
    }
}
