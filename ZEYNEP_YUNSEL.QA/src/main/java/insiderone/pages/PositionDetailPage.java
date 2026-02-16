package insiderone.pages;

import org.openqa.selenium.By;

public class PositionDetailPage extends BasePage {
    private By applyForThisJobButton = By.xpath("//a[@href='https://jobs.lever.co/insiderone/774658ce-0d6e-4b07-a69b-4629fa11d6f3/apply' and not(@data-qa)]");
    private By applicationForm = By.id("application-form");

    public PositionDetailPage clickApplyForThisJobButton() {
        click(applyForThisJobButton);
        return new PositionDetailPage();
    }
    public boolean isFormDisplayed(){
        return isDisplayed(applicationForm);
    }
}
