package insiderone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Homepage extends BasePage {
    private final By wereHiringLink = By.xpath("//a[@data-text=\"We're hiring\"]");
    private final By acceptCookiesButton = By.id("wt-cli-accept-all-btn");

    public boolean isHomepage() {
        return isTitleEquals("Insider One | #1 Platform for AI-Powered Customer Engagement");
    }
    public void acceptCookies() {
        isDisplayed(acceptCookiesButton);
        click(acceptCookiesButton);
    }

    public CareersPage clickWereHiringLink() {
        acceptCookies();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(wereHiringLink));
        Actions actions = new Actions(driver);
        actions.moveToElement(link).click().perform();
        wait.until(ExpectedConditions.elementToBeClickable(wereHiringLink));
        click(wereHiringLink);
        return new CareersPage();

    }

    public CareersPage landsOnCareersPage() {
        clickWereHiringLink();
        return new CareersPage();
    }


}
