package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver=driver;
    }

    //Locators
    private By userNameBox =By.id("username");
    private By passwordBox = By.id("password");
    private By loginButton = By.cssSelector(".fa.fa-2x.fa-sign-in");
    private By errorMessage = By.id("flash");

    //Actions
    public void insertUserName(String name){
        driver.findElement(userNameBox).sendKeys(name);
    }
    public void insertPassword(String password){
        driver.findElement(passwordBox).sendKeys(password);
    }
    public String getErrorMessage(){
       String error= driver.findElement(errorMessage).getText();
       return error;
    }


    public SecureAreaPage clickOnLoginButton(){
        driver.findElement(loginButton).click();
        return new SecureAreaPage(driver);
    }

}
