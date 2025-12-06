package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;
import utils.ConfigReader;

public class LoginSteps extends CommonMethods {

    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() {
        openBrowserAndLaunchApplication();
    }
    @When("user enters empty username field")
    public void user_enters_empty_username_field() {
       sendText("empty",loginPage.usernameBox);
    }
    @When("user enters valid password")
    public void user_enters_valid_password() {
        sendText("Hrm_user@123",loginPage.passwordBox);
    }
    @When("user click on login button")
    public void user_click_on_login_button() {
        click(loginPage.loginButton);

    }
    @Then("user should see an error message")
    public void user_should_see_an_error_message() {
        WebElement errorMes = loginPage.errorMessage;
        String actualErrormessage = errorMes.getText();
        assert actualErrormessage.equals("Invalid credentials");

    }

    @When("user enters valid username")
    public void user_enters_valid_username() {
        sendText("hrm_user", loginPage.usernameBox);
    }
    @When("user enters empty password field")
    public void user_enters_empty_password_field() {
        sendText("empty", loginPage.passwordBox);
    }

    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
        sendText("dkkmc", loginPage.usernameBox);
        sendText("djdfn", loginPage.passwordBox);
    }


    @When("user enter valid username and password")
    public void user_enter_valid_username_and_password() {
        sendText(ConfigReader.read("userName"), loginPage.usernameBox);
        sendText(ConfigReader.read("password"), loginPage.passwordBox);
    }
    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        System.out.println("login was successful");
    }


}
