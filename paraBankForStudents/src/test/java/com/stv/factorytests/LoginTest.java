package com.stv.factorytests;

import com.stv.design.designtests.BasicTest;
import com.stv.factory.factorypages.AccountsOverviewPage;
import com.stv.factory.factorypages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BasicTest {

    private static final String USERNAME = "john";
    private static final String PASSWORD = "demo";

    @Test(description = "Existing customer logs in and lands on Accounts Overview")
    public void existingCustomerCanLogIn() {
        HomePage home = new HomePage();
        Assert.assertTrue(home.isLoaded(), "Parabank home page did not load");

        AccountsOverviewPage overview = home.loginAs(USERNAME, PASSWORD);

        Assert.assertTrue(overview.isOpened(),
                "Accounts Overview page was not displayed after login");
        Assert.assertTrue(overview.getWelcomeText().toLowerCase().contains("welcome"),
                "Welcome greeting is missing from the left panel");
        Assert.assertTrue(overview.sidebarLinkCount() > 0,
                "Sidebar navigation links were not rendered after login");
    }
}
