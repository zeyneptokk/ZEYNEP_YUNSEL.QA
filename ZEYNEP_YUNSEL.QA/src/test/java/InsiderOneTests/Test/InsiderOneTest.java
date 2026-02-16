package InsiderOneTests.Test;

import InsiderOneTests.BaseTest.BaseTest;
import insiderone.pages.CareersPage;
import insiderone.pages.OpenPositionsPage;
import org.junit.Assert;
import org.junit.Test;

public class InsiderOneTest extends BaseTest {
    @Test
    public void testHomepage() {
        var homePageTitle = homepage.isHomepage();
        Assert.assertTrue("Not Homepage", homePageTitle);
    }

    @Test
    public void testGoToCareersPage() {
        CareersPage careersPage = homepage.landsOnCareersPage();
        Assert.assertTrue("Not Careers Page", careersPage.isCareersPage());
        Assert.assertTrue("Not Explore Open Roles Button", careersPage.isExploreOpenRolesButtonDisplayed());
    }

    @Test
    public void testOpenQAPositions() {
        CareersPage careersPage = homepage.landsOnCareersPage();
        careersPage.clickExploreOpenRolesButton();
        OpenPositionsPage openPositionsPage = careersPage.clickSoftDevPositions();
        openPositionsPage.selectLocationDropdown();
        openPositionsPage.selectTeamDropdown();
        Assert.assertTrue("Some jobs does not include 'Quality Assurance' or 'Istanbul, Turkiye'", openPositionsPage.verifyAllJobsFilteredTrue("Quality Assurance", "Istanbul, Turkiye"));
    }

    @Test
    public void testApplicationFormDisplays() {
        CareersPage careersPage = homepage.landsOnCareersPage();
        careersPage.clickExploreOpenRolesButton();
        OpenPositionsPage openPositionsPage = careersPage.clickSoftDevPositions();
        openPositionsPage.selectLocationDropdown();
        openPositionsPage.selectTeamDropdown();
        openPositionsPage.clickApplyButton();
        positionDetailPage.clickApplyForThisJobButton();
        var applicationForm = positionDetailPage.isFormDisplayed();
        Assert.assertTrue("This is not Lever Application Form", applicationForm);
    }
}
