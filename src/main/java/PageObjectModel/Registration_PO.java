package PageObjectModel;

import Common.CommonHelper;
import Common.WebPropertyHelpper;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Registration_PO extends CommonHelper { ;
    @FindBy(xpath = "//td[@class='login_register']")
    public WebElement registrationBtn;
    @FindBy(id = "username")
    public WebElement userNameTxt;
    @FindBy(id = "password")
    public WebElement passwordTxt;
    @FindBy(id = "re_password")
    public WebElement rePasswordTxt;
    @FindBy(id = "full_name")
    public WebElement fullNameTxt;
    @FindBy(id = "email_add")
    public WebElement emailTxt;
    @FindBy(id = "tnc_box")
    public WebElement checkBox;
    @FindBy(xpath = "//input[@value='Register']")
    public WebElement registerBtn;
    @FindBy(xpath = "//span[@class='register_msg']")
    public WebElement registerationSucessMsgTxt;


    //=============================Methods============================================//

    public void createNewAccount() throws InterruptedException {
        clickOnElement(registrationBtn);
        clickAndSetInput(userNameTxt,getRandomUserName());
        clickAndSetInput(passwordTxt, WebPropertyHelpper.getDataFromPropertyFile("commonPasscode"));
        clickAndSetInput(rePasswordTxt, WebPropertyHelpper.getDataFromPropertyFile("commonPasscode"));
        clickAndSetInput(fullNameTxt,getRandomAlpha(7).toUpperCase());
        clickAndSetInput(emailTxt,getRandomUserId());
        sleep(10000);
        clickOnElement(checkBox);
        clickOnElement(registerBtn);
        sleep(10000);
        Assert.assertTrue(isElementDisplayed(registerationSucessMsgTxt,10),"Element not displayed");
        Assert.assertEquals(driver.getCurrentUrl(),"https://adactinhotelapp.com/Register.php","user not registered");
    }


}
