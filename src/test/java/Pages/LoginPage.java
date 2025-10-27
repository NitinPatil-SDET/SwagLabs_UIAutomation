package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameField;

   // @FindBy(className ="input_error form_input")
    //WebElement usernameField;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordField;

    @FindBy(xpath = "//input[@name=\"login-button\"]")
    WebElement loginButton;



    public void insertUsername(String username) {
        usernameField.sendKeys(username);
    }
    public void insertPassword(String password) {
        passwordField.sendKeys(password);
    }
    public void clickLogin() {
        loginButton.click();
    }
}
