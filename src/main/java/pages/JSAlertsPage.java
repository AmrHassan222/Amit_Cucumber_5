package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JSAlertsPage {
    WebDriver driver;
    public JSAlertsPage(WebDriver driver) {
        this.driver=driver;
    }

    //Locators
    private By JSAlertButton = By.cssSelector("button[onclick ='jsAlert()']");
    private By JSConfirmButton = By.cssSelector("button[onclick ='jsConfirm()']");


    //Actions
    public void clickOnJSAlertButton(){
        driver.findElement(JSAlertButton).click();
    }
    public void acceptAlert(){
        driver.switchTo().alert().accept();
    }
    public void dismissAlert(){
        driver.switchTo().alert().dismiss();
    }
    public void clickOnJSConfirmButton(){
        driver.findElement(JSConfirmButton).click();
    }

}
