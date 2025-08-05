package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OnePage {
    WebDriver driver;
    WebDriverWait wait;
    public OnePage(WebDriver driver) {
        this.driver=driver;
    }

    //Locators
    private By startButton = By.xpath("//button[contains(text(),'Start')]");
    private By successMessage =By.xpath("//h4[contains(text(),'Hello')]");

    //Actions
    public void clickOnStartButton(){
        driver.findElement(startButton).click();
        wait= new WebDriverWait(driver, Duration.ofSeconds(50));
        WebElement helloMessage =driver.findElement(successMessage);
        wait.until(ExpectedConditions.visibilityOf(helloMessage));
    }

    public String getSuccessMessage(){
      String message =  driver.findElement(successMessage).getText();
      return message;

    }
}
