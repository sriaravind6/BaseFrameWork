package PageObjectModel;

import Common.CommonHelper;
import Common.WebPropertyHelpper;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class Dashboard_PO extends CommonHelper {
    private String dashboardURI = "https://retail.prd.acu.azure.backbaseservices.com/en/dashboard";
    @FindBy(xpath="//h1[contains(text(),'An active session was closed')]")
    private WebElement activeSectionHeader;
    @FindBy(xpath="//button[@type='button']")
    private WebElement continueBtn;
    public void userNavigateToDashboardPage(){
        if (isElementDisplayed(activeSectionHeader,30))
            clickOnElement(continueBtn);
        waitForUrlToContain(dashboardURI);
        Assert.assertTrue(driver.getCurrentUrl().contains(dashboardURI),"user not navigated to the dashbord");
    }

}
