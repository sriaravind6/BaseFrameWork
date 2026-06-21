package Common;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class CommonHelper extends WebPropertyHelpper{
    public static WebDriverWait wait;
    public boolean isElementPresent(WebElement element){
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean clickOnElement(WebElement element) {
        boolean flag = false;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        if (isElementPresent(element)) {
            try {
                if (element.isDisplayed()) {
                    element.click();
                    flag = true;
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to click element: " + e.getMessage());
            }
        }
        return flag;
    }

    public boolean isElementDisplayed(WebElement element,int time){
        boolean flag = false;
        wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        if (isElementPresent(element)) {
            try {
                if (element.isDisplayed()) {
                    flag = true;
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to is element displayed: " + e.getMessage());
            }
        }
        return flag;
    }

    public void clickAndSetInput(WebElement element,String inputText){
        try{
            isElementDisplayed(element,30);
            element.click();
            element.clear();
            element.sendKeys(inputText);
        }catch (Exception e) {
            throw new RuntimeException("Failed to enter text: " + e.getMessage());
        }
    }

    public String getElementText(WebElement element) {
        try {
            if (isElementPresent(element)) {
                return element.getText();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to get text: " + e.getMessage());
        }
        return "";
    }

    public void scrollToElement(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll: " + e.getMessage());
        }
    }

    public void scrollToElementAndSetValue(WebElement element,String inputText) {
        try {
            JavascriptExecutor js =  ((JavascriptExecutor)driver);
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].setValue("+ inputText+" ");

        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll: " + e.getMessage());
        }
    }

    public boolean clickWhenClickable(WebElement element, int time) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(time));
            WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(element));
            clickableElement.click();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String handleAlert(boolean accept) {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            if (accept) {
                alert.accept();
            } else {
                alert.dismiss();
            }
            return alertText;
        } catch (Exception e) {
            throw new RuntimeException("No alert present: " + e.getMessage());
        }
    }

    public void waitForDomToLoad() {
        boolean flag = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            flag = wait.until(d -> {
                // Casts driver to JavascriptExecutor to check native browser state
                String readyState = ((JavascriptExecutor) d)
                        .executeScript("return document.readyState;")
                        .toString();
                return readyState.equalsIgnoreCase("complete");
            });
        } catch (Exception e) {
            throw new RuntimeException("DOM failed to transition to a complete state within 30 seconds. " + e.getMessage());
        }
    }

    public void waitForUrlToContain(String fractionOfUrl) {
        boolean flag = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            // ExpectedConditions handles the polling internally until the timeout
            flag = wait.until(ExpectedConditions.urlContains(fractionOfUrl));
        } catch (Exception e) {
            throw new RuntimeException("URL did not contain '" + fractionOfUrl + "' within 30 seconds. " + e.getMessage());
        }
    }
    public String getRandomUserName(){
        return getRandomAlphanumeric(8);
    }

    public String getRandomUserId(){
        return "Test"+getRandomAlphanumeric(6)+"@yopmail.com";
    }
}
