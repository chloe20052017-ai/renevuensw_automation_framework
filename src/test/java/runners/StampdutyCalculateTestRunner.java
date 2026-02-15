package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features/stamp_duty.feature",
        glue = {"steps", "support"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)
public class StampdutyCalculateTestRunner {

}
