package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\Admin\\IdeaProjects\\22ndMarBDDCucumberFramework\\src\\test\\java\\Feature\\Ex1_loginToSwaglabValidCredential.feature",
        glue = {"Steps","Hooks"}
)
public class Ex1_SwagLabsLogiinPage extends AbstractTestNGCucumberTests

{

}
