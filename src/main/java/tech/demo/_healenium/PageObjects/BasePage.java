package tech.demo._healenium.PageObjects;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tech.demo._healenium.Utils.ConfigReader;

import java.time.Duration;

public class BasePage {
    protected SelfHealingDriver _driver;
    protected WebDriverWait _wait;

    public BasePage(SelfHealingDriver driver)
    {
        this._driver = driver;
    }

    void configureWaitMechanism(Duration waitTime)
    {
        this._wait = new WebDriverWait(this._driver, waitTime);
    }

    WebElement getElement(By selector)
    {
        int waitTime = Integer.parseInt(ConfigReader.getProperty("WAIT_TIME"));
        this.configureWaitMechanism(Duration.ofSeconds(waitTime));
        return _wait.until(ExpectedConditions.presenceOfElementLocated(selector));
    }

    void clickElement(By selector)
    {
        getElement(selector).click();
    }

    String getTextContent(By selector)
    {
        return this.getElement(selector).getText();
    }

    String getPageTitle()
    {
        return this._driver.getTitle();
    }
}
