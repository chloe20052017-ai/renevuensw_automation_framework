package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features/openlibrary_author.feature",
        glue = {"steps"},
        tags = "@api and not @ignore",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/api.html",
                "json:target/cucumber-reports/api.json"
        },
        monochrome = true
)
public class ApiTestRunner {
}