package tech.demo.healenium.StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tech.demo._healenium.PageObjects.DynamicPage;
import tech.demo._healenium.Utils.ScreenshotTaker;

public class StepDefinition {
    private final ScreenshotTaker screenshotTaker = new ScreenshotTaker(Hooks.driver);
    private final DynamicPage dynamicPage = new DynamicPage(Hooks.driver);

    @Given("I am on the Healenium demo page")
    public void i_am_on_the_healenium_demo_page() {
        assert(dynamicPage.isUserOnTestPage());
        screenshotTaker.takeScreenshot("On_The_Test_Page");
    }

    @When("I click the test button")
    public void i_click_the_test_button() {
        dynamicPage.clickTestButton();
        screenshotTaker.takeScreenshot("Clicking_Test_Button");
    }

    @When("I click the generate button to change locators")
    public void i_click_the_generate_button_to_change_locators() {
        dynamicPage.clickGenerateButton();
        assert(dynamicPage.isElementIdChanged());
        screenshotTaker.takeScreenshot("Dynamically_Changing_Page_Locators");
    }

    @Then("the test should pass despite changes")
    public void the_test_should_pass_despite_changes() {
        assert(dynamicPage.isTestButtonClicked());
        screenshotTaker.takeScreenshot("Healenuim_Magic");
    }
}
