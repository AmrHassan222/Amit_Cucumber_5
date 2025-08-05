package Stepsdef;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import pages.SecureAreaPage;

public class LoginSteps {

    WebDriver driver = Hooks.getDriver();
    HomePage homePage= new HomePage(driver);
    LoginPage loginPage;
    SecureAreaPage secureAreaPage;

    @Given("User opens home page  and click on form Authentication")
    public void user_opens_home_page_and_click_on_form_authentication() {
       loginPage= homePage.clickOnForumAuthenticationLink();

    }

    @When("user enter valid username and password and then click on login button")
    public void userEnterValidUsernameAndPasswordAndThenClickOnLoginButton() {
        loginPage.insertUserName("tomsmith");
        loginPage.insertPassword("SuperSecretPassword!");
        secureAreaPage = loginPage.clickOnLoginButton();
    }


    @Then("user is directed to secure area page and success massage appears")
    public void userIsDirectedToSecureAreaPageAndSuccessMassageAppears() {

            String success = secureAreaPage.getSuccessMessage();
            String mag="You logged into a secure area!";
            Assert.assertTrue(success.contains(mag));

        }


    @Then("Error massage appears")
    public void errorMassageAppears() {
       String error= loginPage.getErrorMessage();
       String meg="Your username is invalid!";
       Assert.assertTrue(error.contains(meg));
    }

    @When("user enter invalid {string} and {string} and then click on login button")
    public void userEnterInvalidAndAndThenClickOnLoginButton(String username, String password) {
        loginPage.insertUserName(username);
        loginPage.insertPassword(password);
        loginPage.clickOnLoginButton();

    }


}

