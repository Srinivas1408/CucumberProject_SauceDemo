package hooks;

import driverInstance.DriverFactory;
import driverInstance.PageContext;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks
{
    PageContext context;
    private static final String SCREENSHOT_DIR = "target/screenshots/";

    public Hooks(PageContext context)
    {
        this.context = context;
    }

    @Before
    public void beforeScenario()
    {
        String browser = System.getProperty("browser", "edge");
        RemoteWebDriver driver = DriverFactory.createDriver(browser);
        context.setDriver(driver);
        context.setWait(new WebDriverWait(driver, Duration.ofSeconds(10)));
        context.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        context.getDriver().get("https://www.saucedemo.com/");
    }

    @After
    public void tearDown(Scenario scenario)
    {
        if (scenario.isFailed())
        {
            captureScreenshot(scenario, "FAILED");
        }
        if (context.getDriver() != null)
        {
            context.getDriver().quit();
        }
    }

    private void captureScreenshot(Scenario scenario, String moment)
    {
        try
        {
            byte[] screenshot = context.getDriver().getScreenshotAs(OutputType.BYTES);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            String screenshotName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + "_" + moment + "_" + timestamp + ".png";
            Path dirPath = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dirPath);
            Path filePath = dirPath.resolve(screenshotName);
            Files.write(filePath, screenshot);
            scenario.attach(screenshot, "image/png", screenshotName);
        }
        catch (Exception ignored)
        {
        }
    }
}
