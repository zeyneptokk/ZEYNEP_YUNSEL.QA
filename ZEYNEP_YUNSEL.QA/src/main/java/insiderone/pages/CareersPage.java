package insiderone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CareersPage extends BasePage {
    private By softwareDevOpenPositionsLink = By.xpath("//a[contains(@href,'team=Software')]");
    private By exploreOpenRolesButton = By.cssSelector("a.inso-btn-m[href='#open-roles']");

    public boolean isCareersPage() {
        return isTitleEquals("Insider One Careers | Find Your Next Opportunity Here");
    }

    public boolean isExploreOpenRolesButtonDisplayed() {
        return isDisplayed(exploreOpenRolesButton);
    }

    public void clickExploreOpenRolesButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(exploreOpenRolesButton));
        click(exploreOpenRolesButton);

    }
    public OpenPositionsPage clickSoftDevPositions() {
        clickExploreOpenRolesButton();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(softwareDevOpenPositionsLink));
        click(softwareDevOpenPositionsLink);
        return new OpenPositionsPage();
    }

}
