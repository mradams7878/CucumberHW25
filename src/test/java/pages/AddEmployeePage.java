package pages;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class AddEmployeePage extends CommonMethods {

    @FindBy(xpath="(//a[@class='oxd-topbar-body-nav-tab-item'])[2]")
    public WebElement addEmployeeButton;

    @FindBy(xpath="//input[@name='firstName']")
    public WebElement firstNamebox;

    @FindBy(xpath="//input[@name='lastName']")
    public WebElement lastNamebox;

    @FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement saveButton;

    @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement employeeidBox;

    @FindBy(xpath="//button[@type='submit']")
    public WebElement searchButton;

    @FindBy(xpath="//div[contains(text(),'Scott')]")
    public WebElement firstNameFindbox;

    @FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[1]")
    public WebElement errorMess;








    public AddEmployeePage(){
        PageFactory.initElements(driver,this);
    }









}
