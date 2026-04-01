package tech.demo._healenium.PageObjects;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;

public class DynamicPage extends BasePage {

    //Locators
    private final By loc_btnTest = By.xpath("//button[@id=\"test_button\"]");
    private final By loc_btnGenerate = By.xpath("//button[@id=\"generate_button\"]");
    private final By loc_msgChange = By.xpath("//div[@id=\"msg\"]");
    private final By loc_TtlHeader = By.xpath("//h1");

    public DynamicPage(SelfHealingDriver driver) {
        super(driver);
    }

    public void clickTestButton() {
        clickElement(loc_btnTest);
    }

    public void clickGenerateButton() {
       clickElement(loc_btnGenerate);
    }

    public String getMessage()
    {
        return getTextContent(loc_msgChange);
    }

    //Assertion Methods
    public boolean isTestButtonClicked()
    {
     return getMessage().contentEquals("Test Button Clicked!");
    }

    public boolean isUserOnTestPage()
    {
      return getPageTitle().equals("Healenium Demo Page") &&
              getElement(loc_TtlHeader).getText().
              equals("Healenium Interactive Demo");
    }

    public boolean isElementIdChanged()
    {
        String expectedMsg = "ID Changed to: ";
        return getMessage().contains(expectedMsg);
    }


}
