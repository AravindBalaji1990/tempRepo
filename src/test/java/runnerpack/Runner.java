package runnerpack;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/",
        glue = "stepdefinitionpack",
        dryRun = false,
        monochrome = true,
        plugin = {"pretty", "html:target/cucumber-html.html", "json:target/cucumber-json.json"}
)
public class Runner {
}
