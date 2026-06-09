package com.stv.factorytests;

import com.stv.design.designtests.BasicTest;
import com.stv.factory.factorypages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.stv.framework.core.lib.ParaBankPageURLs.START_URL;

/**
 * BUG-001 regression test.
 * Expected: clicking Log In with empty Username and Password must not submit
 * the form; the user stays on the home page and inline validation appears.
 * Actual (defect): the form submits and a generic server "Error!" page is shown.
 * This test asserts the expected behaviour and therefore fails while the bug exists.
 */
public class EmptyLoginSubmissionTest extends BasicTest {

    @Test(description = "BUG-001: empty Log In must not submit and must show inline validation")
    public void emptyLoginShouldNotSubmitAndShouldShowInlineValidation() {
        HomePage home = new HomePage();
        Assert.assertTrue(home.isLoaded(), "Home page did not load");

        home.submitEmptyLogin();

        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertEquals(currentUrl, START_URL,
                "Form was submitted to the server instead of being blocked client-side. "
                        + "Browser landed on: " + currentUrl);

        Assert.assertFalse(isGenericServerErrorShown(),
                "A generic server error page was rendered after submitting empty fields. "
                        + "Empty input should be caught with inline validation before any "
                        + "request is sent.");

        Assert.assertTrue(hasInlineRequiredFieldMessage(),
                "No inline 'This field is required.' style validation was shown next to "
                        + "the empty Username/Password inputs.");
    }

    private boolean isGenericServerErrorShown() {
        try {
            WebElement errorTitle = getDriver()
                    .findElement(By.cssSelector("#rightPanel h1.title"));
            return errorTitle.isDisplayed()
                    && errorTitle.getText().trim().equalsIgnoreCase("Error!");
        } catch (NoSuchElementException ok) {
            return false;
        }
    }

    private boolean hasInlineRequiredFieldMessage() {
        String panel = getDriver().findElement(By.id("loginPanel")).getText().toLowerCase();
        return panel.contains("required")
                || panel.contains("please fill")
                || panel.contains("please enter");
    }
}
