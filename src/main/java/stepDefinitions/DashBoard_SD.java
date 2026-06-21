package stepDefinitions;

import Common.CommonHelper;
import Common.POInitilization;
import PageObjectModel.Dashboard_PO;
import PageObjectModel.DataBase_PO;
import PageObjectModel.Login_PO;
import PageObjectModel.Registration_PO;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;

public class DashBoard_SD extends POInitilization {
    Dashboard_PO dashboardPo = getPage(Dashboard_PO.class);
    DataBase_PO databasePo = getPage(DataBase_PO.class);

    @Given("^user navigate to dashboard page$")
    public void userNavigateToTheDashboard() {
        dashboardPo.userNavigateToDashboardPage();
        databasePo.getDataBaseConnection();
    }
}
