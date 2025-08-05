package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

public HomePage(WebDriver driver){
    this.driver=driver;

}

//Locators
  private By formAuthenticationLink = By.linkText("Form Authentication");
private By dynamicLoadingLink = By.linkText("Dynamic Loading");
private By jsAlertLink = By.linkText("JavaScript Alerts");

//Actions
   public LoginPage clickOnForumAuthenticationLink(){
        driver.findElement(formAuthenticationLink).click();
        return new LoginPage(driver);


    }



    public DynamicLoadingPage clickOnDynamicLoadingLink(){
        driver.findElement(dynamicLoadingLink).click();
        return new DynamicLoadingPage(driver);
    }
    public JSAlertsPage clickOnJSAlertsLink(){
       driver.findElement(jsAlertLink).click();
       return new JSAlertsPage(driver);
    }



}
