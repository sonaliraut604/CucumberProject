package StepsDefinationsFile;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/FeatureWithTags",
glue= {"StepsDefinationsFile"},
tags= "@Smoke  and @Regression"
)
				


public class TestRunner_RunWithTag {

	
	
	
}
