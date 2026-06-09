package com.stv.factorytests;

import com.stv.design.designtests.BasicTest;
import com.stv.factory.factorypages.ForgotLoginInfoPage;
import com.stv.factory.factorypages.ForgotLoginInfoPage.LookupData;
import com.stv.factory.factorypages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * BUG-002 regression test.
 * Expected: submitting the "Forgot login info?" form with data that does not
 * match any account must show a helpful next-steps message (e.g. a support
 * link in the main content area).
 * Actual (defect): only a single line — "The customer information provided
 * could not be found." (or an "internal error" page) — is shown, with no
 * guidance on what to do next.
 * This test asserts the expected behaviour and therefore fails while the bug exists.
 */
public class ForgotLoginInfoDeadEndTest extends BasicTest {

    @Test(description = "BUG-002: failed lookup must offer next-steps guidance, not a dead end")
    public void failedLookupShouldOfferNextStepsGuidance() {
        HomePage home = new HomePage();
        Assert.assertTrue(home.isLoaded(), "Home page did not load");

        ForgotLoginInfoPage lookup = home.openForgotLoginInfoPage();
        Assert.assertTrue(lookup.isOpened(), "Forgot Login Info page did not open");

        LookupData bogus = new LookupData(
                "NoSuch", "Customer",
                "999 Nowhere Rd", "Atlantis", "ZZ", "00000",
                "999-99-9999");

        ForgotLoginInfoPage result = lookup.submitLookup(bogus);

        Assert.assertTrue(
                result.mainContentHasSupportLink(),
                "Failed-lookup result has no link to contact/support in the main content. "
                        + "Main content was: \"" + result.getMainContentText() + "\"");

        Assert.assertTrue(
                result.mainContentHasNextStepsGuidance(),
                "Failed-lookup result does not tell the customer what to do next. "
                        + "Error message was: \"" + result.getErrorMessage() + "\"");
    }
}
