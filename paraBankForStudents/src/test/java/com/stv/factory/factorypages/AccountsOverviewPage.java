package com.stv.factory.factorypages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class AccountsOverviewPage extends FactoryPage {

    @FindBy(css = "div#showOverview h1.title")
    private WebElement accountsOverviewHeader;

    @FindBy(css = "table#accountTable")
    private WebElement accountTable;

    @FindBy(css = "#leftPanel p.smallText")
    private WebElement welcomeText;

    @FindBys({
            @FindBy(id = "leftPanel"),
            @FindBy(tagName = "a")
    })
    private List<WebElement> sidebarLinks;

    public boolean isOpened() {
        try {
            waitVisible(accountsOverviewHeader);
            return accountTable.isDisplayed();
        } catch (RuntimeException notRendered) {
            return false;
        }
    }

    public String getWelcomeText() {
        return waitVisible(welcomeText).getText().trim();
    }

    public int sidebarLinkCount() {
        return sidebarLinks.size();
    }
}
