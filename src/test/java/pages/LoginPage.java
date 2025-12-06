package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class LoginPage extends CommonMethods {

     @FindBy(xpath = "//input[@name='username']")
    public WebElement usernameBox;

     @FindBy(xpath = "//input[@name='password']")
    public WebElement passwordBox;

     @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginButton;

    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    public WebElement errorMessage;

     public LoginPage(){
         PageFactory.initElements(driver,this);


     }



}

