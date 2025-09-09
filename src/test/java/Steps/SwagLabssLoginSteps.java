package Steps;

import LibraryFiles.DriverFactory;
import LibraryFiles.UtilityClass;
import POMClasses.SwagLabHomePage;
import POMClasses.SwagLabLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class SwagLabssLoginSteps
{
    SwagLabLoginPage login=new SwagLabLoginPage(DriverFactory.driver);
    SwagLabHomePage home=new SwagLabHomePage(DriverFactory.driver);
    @Given("User is on Swag lab login")
    public void user_is_on_swag_lab_login() throws IOException {
        String url = UtilityClass.getPFData("URL");
        DriverFactory.driver.get(url);
    }

    @When("User enter username on swaglab login page {string}")
    public void user_enter_username_on_swaglab_login_page(String unValue) {
        login.inpSwagLabLoginPageUsername(unValue);
    }

    @When("User enter password on swaglab login page {string}")
    public void user_enter_password_on_swaglab_login_page(String pwdValue) {
        login.inpSwagLabLoginPagePassword(pwdValue);
    }

    @When("User click on login btn on swaglab login page")
    public void user_click_on_login_btn_on_swaglab_login_page() {
        login.clickSwagLabLoginPageLoginBtn();

    }

    @Then("Home page visible with logo text {string}")
    public void home_page_visible_with_logo_text(String expLogoText) {
        String actLogoText= home.getSwagLabHomePageLogoText();
        Assert.assertEquals(actLogoText,expLogoText,"Failed actual and expected are missmatched");
    }

    @Then("Error Massage {string} should visible")
    public void error_massage_should_visible(String ExpErrorMsg) {

        String actErrorMsg = login.getSwagLabLoginPageErrorMsg();
        Assert.assertEquals(actErrorMsg,ExpErrorMsg,"Fail actual and expected");
    }

}
