package PageObjectModel;

import Common.CommonHelper;
import Common.POInitilization;
import Common.WebPropertyHelpper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_PO extends CommonHelper {
    @FindBy(xpath = "//input[@id='identity-web-auth-login-username-input']")
    private WebElement usernameTxtBox;
    @FindBy(xpath = "//input[@id='identity-web-auth-login-password-input']")
    private WebElement passwordTxtBox;
    @FindBy(xpath = "//button[@id='identity-web-auth-login-submit-button_load-button']")
    private WebElement loginBtn;

    /******************** Web Page Methods *************************/

    public void userGetLoginToApplication(String username,String password){
        clickAndSetInput(usernameTxtBox,username);
        clickAndSetInput(passwordTxtBox,password);
        clickOnElement(loginBtn);

    }

}
