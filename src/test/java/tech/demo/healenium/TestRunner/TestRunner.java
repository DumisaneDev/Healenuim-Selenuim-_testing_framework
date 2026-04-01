package tech.demo.healenium.TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "tech.demo.healenium.StepDefinitions",
        plugin = {"pretty", "json:target/CucumberReport.json"},
        publish = true
)

public class TestRunner {

}
