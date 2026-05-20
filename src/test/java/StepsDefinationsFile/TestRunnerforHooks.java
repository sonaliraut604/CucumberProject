package StepsDefinationsFile;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/HookdDemo" ,glue= {"StepsForHooks"},
monochrome=true,
plugin={"pretty","junit:target/JunitReports/repots.xml",
		         "json:target/JSONReports/repots.json"},

tags="@smoketests" )
public class TestRunnerforHooks {

}
