package insiderone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class OpenPositionsPage extends BasePage{
    private By locationDropdown = By.xpath("//div[contains(@aria-label, 'Location:')]");
    private By teamDropdown = By.xpath("//div[contains(@aria-label, 'Team')]");
    private By jobsTitle = By.xpath("//a[contains(@class, 'posting-title')]");
    private By positionTitle = By.xpath(".//h5[@data-qa='posting-name']");
    private By locationTitle = By.xpath(".//span[contains(@class,'location')]");
    private By applyButton = By.xpath("//a[@href='https://jobs.lever.co/insiderone/774658ce-0d6e-4b07-a69b-4629fa11d6f3' and contains(@class,'posting-btn-submit')]");

    public OpenPositionsPage selectLocationDropdown() {
        click(locationDropdown);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='category-link' and text()='Istanbul, Turkiye']")));
        option.click();
        return this;
    }

    public OpenPositionsPage selectTeamDropdown() {
        click(teamDropdown);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='category-link' and text()='Quality Assurance']")));
        option.click();
        return this;
    }
    public boolean verifyAllJobsFilteredTrue(String expectedJobTitle, String expectedLocationTitle) {
        List<WebElement> jobs = driver.findElements(jobsTitle);
        for (WebElement job : jobs) {
            String jobTitle = job.findElement(jobsTitle).getText();
            String locationTitle = job.findElement(positionTitle).getText();
            if (!jobTitle.contains(expectedJobTitle) && locationTitle.contains(expectedLocationTitle)){
                return false;
            }
        }
        return true;
    }

    public OpenPositionsPage clickApplyButton() {
        click(applyButton);
        return new OpenPositionsPage();
    }

}
