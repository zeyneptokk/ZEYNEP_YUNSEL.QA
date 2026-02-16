package insiderone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    public static WebDriver driver;

    public void setDriver(WebDriver driver) {
        BasePage.driver = driver;
    }

    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }
    protected String getTitle(){
        return driver.getTitle();
    }

    protected void click(By locator) {
        find(locator).click();
    }

    protected boolean isDisplayed(By locator) {
        return driver.findElement(locator).isDisplayed();
    }
    protected boolean isTitleEquals(String expectedTitle) {
        return getTitle().equals(expectedTitle);
    }

    protected void selectFromDropDown(By locator, String option) {
        find(locator).click();
        By optionLocator = By.xpath("//option[text()='" + option + "']");
        find(optionLocator).click();
    }
}
