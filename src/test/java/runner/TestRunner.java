package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = "src/main/resources/feature/login.feature",glue = "Stepsdef",plugin ={"pretty","html:target/report/LoginReport.html"})
public class TestRunner extends AbstractTestNGCucumberTests {

}
