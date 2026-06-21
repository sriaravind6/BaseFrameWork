package stepDefinitions;

import Common.POInitilization;
import PageObjectModel.API_PO;
import PageObjectModel.Dashboard_PO;
import PageObjectModel.DataBase_PO;
import io.cucumber.java.en.Given;

public class Api_SD extends POInitilization {
   API_PO apiPo = getPage(API_PO.class);

    @Given("^user get hit the api$")
    public void userNavigateToTheDashboard() {
        apiPo.getRequestWithStatusCode(getDataFromPropertyFile("baseUri"),
                "/users",200).getBody().prettyPrint();
    }
}
