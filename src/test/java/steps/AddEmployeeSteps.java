package steps;

import com.google.common.collect.Maps;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.xslf.model.CharacterPropertyFetcher;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;
import utils.DbReader;
import utils.ExcelReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEmployeeSteps extends CommonMethods {
    String expectedFN;
    String expectedMN;
    String expectedLN;

    @When("user clicks on Add Employee button")
    public void user_clicks_on_add_employee_button() {
        // WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1]"));
        click(dashboardPage.addEmpOption);
    }
    @When("user enters firstname and middle name and lastname")
    public void user_enters_firstname_and_middle_name_and_lastname() {
        //  WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText("drae", addEmployeePage.firstNameloc);

        //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
        sendText("dee",addEmployeePage.middleNameloc);

        // WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
        sendText("adam", addEmployeePage.lastNameloc);

    }
    @When("user copy the employee id")
    public void user_copy_the_employee_id() {
        WebElement numberElement=driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
            String copyNumber=numberElement.getText();
        System.out.println(copyNumber);

    }
    @When("user clicks on employee list tab")
    public void user_clicks_on_employee_list_tab() {
       click(addEmployeePage.employeeListTab);

    }
    @When("user enters employee id")
    public void user_enters_employee_id() throws InterruptedException {
        WebElement numberElement=driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        String copyNumber=numberElement.getText();
        Thread.sleep(2000);
        WebElement numberElement2=driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        addEmployeePage.employeeIDBox.sendKeys(copyNumber);

    }
    @Then("user will be able to validate Employee info")
    public void user_will_be_able_to_validate_employee_info() {
        String firstName=addEmployeePage.firstNameloc.getText();
        String lastName=addEmployeePage.lastNameloc.getText();
        Assert.assertEquals("drae",firstName);
        Assert.assertEquals("adam", lastName);
    }
    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        //  WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
        click(addEmployeePage.saveButton);
    }
    @Then("employee is added successfully")
    public void employee_is_added_successfully() {
        String query="select emp_id,emp_firstname,emp_middle_name,emp_lastname from hs_hr_employee";
        List<Map<String,String>> dataFromDb= DbReader.fetch(query);
        String actualFN=dataFromDb.get(0).get("emp_firstname");
        String actualMN=dataFromDb.get(0).get("emp_middle_name");
        String actualLN=dataFromDb.get(0).get("emp_lastname");
        Assert.assertEquals(expectedFN,actualFN);
        Assert.assertEquals(expectedMN,actualMN);
        Assert.assertEquals(expectedLN,actualLN);


    }
    @When("user enters {string} {string} and {string} values")
    public void user_enters_and_values(String firstname, String middlename, String lastname) throws InterruptedException {
        Thread.sleep(1000);
        sendText("tariq",addEmployeePage.firstNameloc);

        Thread.sleep(1000);
        sendText("ms",addEmployeePage.middleNameloc);

        Thread.sleep(1000);
        sendText("ahmed",addEmployeePage.lastNameloc);
        expectedFN="tariq";
        expectedMN="ms";
        expectedLN="ahmed";
    }
    @When("user enters {string} {string} and {string} field values")
    public void user_enters_and_field_values(String firstname, String middlename, String lastname) throws InterruptedException {
        Thread.sleep(1000);
        WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText(firstname, firstNameloc);

        Thread.sleep(1000);
        WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
        sendText(middlename, middleNameloc);

        Thread.sleep(1000);
        WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
        sendText(lastname, lastNameloc);
    }
    @When("user enters firstname and middlename and lastname field values")
    public void user_enters_firstname_and_middlename_and_lastname_field_values
            (DataTable dataTable) throws InterruptedException {

        List<Map<String, String>> employeeNames = dataTable.asMaps();
        for (Map<String, String> employee  : employeeNames){

            //reading the values based on the keys and fill it in the fields
            Thread.sleep(1000);
            WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
            sendText(employee.get("firstname"), firstNameloc);

            Thread.sleep(1000);
            WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
            sendText(employee.get("middlename"), middleNameloc);

            Thread.sleep(1000);
            WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
            sendText(employee.get("lastname"), lastNameloc);

            WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
            click(saveButton);

            Thread.sleep(1000);
            WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1]"));
            click(addEmpOption);
        }

    }

    @When("user enters firstname and middlename and lastname field values using excel and verify them")
    public void user_enters_firstname_and_middlename_and_lastname_field_values_using_excel_and_verify_them() throws IOException, InterruptedException {
        List<Map<String,String>> newEmployees = ExcelReader.read();
        for (Map<String, String> employee  : newEmployees){

            //reading the values based on the keys and fill it in the fields
            Thread.sleep(1000);
            WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
            sendText(employee.get("firstName"), firstNameloc);

            Thread.sleep(1000);
            WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
            sendText(employee.get("middleName"), middleNameloc);

            Thread.sleep(1000);
            WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
            sendText(employee.get("lastName"), lastNameloc);

            WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
            click(saveButton);

            Thread.sleep(1000);
            WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1]"));
            click(addEmpOption);
        }

    }

}

