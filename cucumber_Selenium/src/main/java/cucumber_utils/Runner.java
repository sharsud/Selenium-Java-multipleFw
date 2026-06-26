package cucumber_utils;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;



@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/java/Cucumber_Selenium/Feature"
        ,glue={"cucumber_Stepdefs"},
 tags="@tag2"
 )
 
public class Runner {
 
}