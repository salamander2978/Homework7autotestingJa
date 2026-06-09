package com.stv.factory.factorypages;

import com.stv.design.designpages.Page;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class FactoryPage extends Page {

    protected static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);

    protected FactoryPage() {
        PageFactory.initElements(getDriver(), this);
    }

    protected WebElement waitVisible(WebElement element) {
        return new WebDriverWait(getDriver(), DEFAULT_TIMEOUT)
                .until(ExpectedConditions.visibilityOf(element));
    }

    protected void safeClick(WebElement element) {
        new WebDriverWait(getDriver(), DEFAULT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(element))
                .click();
    }

    protected void safeType(WebElement element, String value) {
        WebElement target = waitVisible(element);
        target.clear();
        target.sendKeys(value);
    }
}
