package StepsDefinationsFile;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features" ,glue= {"StepsDefinationsFile"},
monochrome=true,
plugin={"pretty","junit:target/JunitReports/repots.xml",
		         "json:target/JSONReports/repots.json"},

tags="@smoketests" )
				


public class TestRunner {

	
	
	
}
