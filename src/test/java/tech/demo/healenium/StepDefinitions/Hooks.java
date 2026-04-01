package tech.demo.healenium.StepDefinitions;

import com.epam.healenium.SelfHealingDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import tech.demo._healenium.Utils.ConfigReader;

import java.io.File;

public class Hooks {
    public static WebDriver delegate;
    public static SelfHealingDriver driver;

    @Before
    public void setup() {
        String browser = ConfigReader.getProperty("Browser");
        String testSite = ConfigReader.getProperty("TEST_URL");

        if (!testSite.contains("://")) {
            testSite = new File(testSite).toURI().toString();
        }

        delegate = BrowserConfig(browser);

        driver = SelfHealingDriver.create(delegate);
        driver.manage().window().maximize();
        driver.get(testSite);
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private static WebDriver BrowserConfig(String browser) {
        System.setProperty("webdriver.chrome.driver", "Drivers/chromedriver.exe");
        System.setProperty("webdriver.firefox.driver", "Drivers/geckodriver.exe");
        System.setProperty("webdriver.edge.driver", "Drivers/msedgedriver.exe");

//        WebDriverManager.firefoxdriver().setup();
//        WebDriverManager.edgedriver().setup();
//        WebDriverManager.edgedriver().setup();

        switch (browser.toLowerCase()) {
            case "firefox" -> {
                return new FirefoxDriver();
            }
            case "edge" -> {
                return new EdgeDriver();
            }
            case "chrome" -> {
                return new ChromeDriver();
            }
            default -> throw new IllegalArgumentException();
        }
    }
}
