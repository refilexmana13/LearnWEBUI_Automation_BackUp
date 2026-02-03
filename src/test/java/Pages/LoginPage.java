package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By inputTextUsername = By.cssSelector("input#user-name");
    By inputTextPassword = By.xpath("//*[@id=\"password\"]");
    By loginButton = By.id("login-button");

    public LoginPage (WebDriver driver){
        this.driver = driver;
    }

    public void inputUsername (String username){
        driver.findElement(inputTextUsername).sendKeys(username);
    }

    public void inputPassword (String password){
        driver.findElement(inputTextPassword).sendKeys(password);
    }

    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }
}
