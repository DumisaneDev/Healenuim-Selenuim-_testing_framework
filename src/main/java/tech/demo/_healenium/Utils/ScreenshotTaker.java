package tech.demo._healenium.Utils;

import com.epam.healenium.SelfHealingDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import tech.demo._healenium.PageObjects.BasePage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;


public class ScreenshotTaker extends BasePage {
    private final Logger log = LoggerFactory.getLogger(ScreenshotTaker.class);
    private final String srcn_path = ConfigReader.getProperty("SCREENSHOT_PATH");

    public ScreenshotTaker(SelfHealingDriver driver)
    {
        super(driver);
    }

    public void takeScreenshot(String step)
    {
        try
        {
            File screebshotFile = ((TakesScreenshot) _driver.getDelegate()).getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().toString().replace(":", "-");
            FileUtils.copyFile(screebshotFile, new File(String.format("%s %s_%s.jpeg", this.srcn_path, step, timestamp)));
        }
        catch (IOException e)
        {
            log.error("CRITICAL: Unable to take screenshot in requested directory");
        }
    }
}
