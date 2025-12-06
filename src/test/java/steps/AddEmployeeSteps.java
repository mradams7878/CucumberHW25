package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;

public class AddEmployeeSteps extends CommonMethods {

    @When("user click on PIM option")
    public void user_click_on_pim_option() {
        click(dashboardPage.pimpButton);
    }
    @When("user click on Add Employee button")
    public void user_click_on_add_employee_button() {
        click(addEmployeePage.addEmployeeButton);
    }
    @When("user enter firstname and lastname")
    public void user_enter_firstname_and_lastname() {
        sendText("Scott", addEmployeePage.firstNamebox);
        sendText("Hall", addEmployeePage.lastNamebox);
    }
    @When("user click on save button")
    public void user_click_on_save_button() {
        click(addEmployeePage.saveButton);
    }
    @Then("employee is added successfully")
    public void employee_is_added_successfully() {
        System.out.println("Employee added successfully");
    }

    @When("user enters employee ID number")
    public void user_enters_employee_id_number() {
        sendText("0528",addEmployeePage.employeeidBox);
    }
    @When("user click on search button")
    public void user_click_on_search_button() {
        click(addEmployeePage.searchButton);
    }
    @Then("user will be able to find patient record")
    public void user_will_be_able_to_find_patient_record() {
        WebElement patientFind = addEmployeePage.firstNameFindbox;
        String patientName = patientFind.getText();
        assert patientName.equals("Scott");

    }

    @Then("user will get an error message")
    public void user_will_get_an_error_message() {
        WebElement errorMe = addEmployeePage.errorMess;
        String fullerrorMessage = errorMe.getText();
        assert fullerrorMessage.equals("Required");

    }





}
