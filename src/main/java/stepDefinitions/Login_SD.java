package stepDefinitions;


import Common.POInitilization;
import PageObjectModel.Login_PO;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;


public class Login_SD extends POInitilization {
    private Login_PO loginPo = getPage(Login_PO.class);

    @When("^user enter \"([^\"]*)\" and \"([^\"]*)\"$")
    public void userLogIntoApplication(String username, String password) {
        loginPo.userGetLoginToApplication(getDataFromPropertyFile(username), getDataFromPropertyFile(password));
    }






}
