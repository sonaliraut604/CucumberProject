package StepsDefinationsFile;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features" ,glue= {"StepsDefinationsFile"},
monochrome=true,
plugin={"pretty","junit:target/JunitReports/LoginDemo.xml",
		         "json:target/JSONReports/LoginDemo.json"}

		
		)
public class LoginDemoRunner {

}
