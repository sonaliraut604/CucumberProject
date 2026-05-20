package StepsDefinationsFile;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Features\\BackGroundDemo\\BackGroud.feature" ,glue= {"StepsDefinationsFile"},
monochrome=true,
plugin={"pretty","junit:target/JunitReports/repots.xml",
		         "json:target/JSONReports/repots.json"}
)

public class TestRunnerForBackground {

}
