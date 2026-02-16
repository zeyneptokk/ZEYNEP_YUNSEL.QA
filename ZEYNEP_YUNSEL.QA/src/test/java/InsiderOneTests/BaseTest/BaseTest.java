package InsiderOneTests.BaseTest;

import insiderone.pages.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class BaseTest {
    protected WebDriver driver;
    protected BasePage basePage;
    protected Homepage homepage;
    protected CareersPage careersPage;
    protected OpenPositionsPage openPositionsPage;
    protected PositionDetailPage positionDetailPage;
    private String url = "https://insiderone.com/";

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        basePage = new BasePage();
        basePage.setDriver(driver);
        homepage = new Homepage();
        careersPage = new CareersPage();
        positionDetailPage = new PositionDetailPage();
    }
    @Rule
    public TestWatcher watchman = new TestWatcher() {
        @Override
        protected void failed(Throwable e, Description description) {
            takeScreenshot(description.getMethodName());
        }
    };
    protected void takeScreenshot(String methodName) {
        TakesScreenshot screenshot = ((TakesScreenshot) driver);
        File source = screenshot.getScreenshotAs(OutputType.FILE);

        String destinationPath = "screenshots/" + methodName + System.currentTimeMillis() +".png";
        File destination = new File(destinationPath);

        try {
            destination.getParentFile().mkdirs();
            Files.copy(source.toPath(), destination.toPath());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
