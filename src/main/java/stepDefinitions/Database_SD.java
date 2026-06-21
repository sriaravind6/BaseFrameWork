package stepDefinitions;

import Common.POInitilization;
import PageObjectModel.API_PO;
import PageObjectModel.DataBase_PO;
import io.cucumber.java.en.Given;

public class Database_SD extends POInitilization {
   DataBase_PO databasePo = getPage(DataBase_PO.class);

    @Given("^user connect to DB$")
    public void userNavigateToTheDashboard() {
        databasePo.getDataBaseConnection();
    }
}
