package stepDefinitions;

import Common.CommonHelper;
import io.cucumber.java.en.Given;

public class HomePage_SD extends CommonHelper {
    @Given("user launch bowser and open the {string}")
    public void user_launch_bowser_and_open_the(String string) {
        driver.get(getDataFromPropertyFile(string));
    }

}
