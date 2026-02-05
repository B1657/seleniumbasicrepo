package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class aLoginPage {
    WebDriver driver;
    By UsernameInput= By.xpath("//input[@placeholder='Username']");
    By Passwordinput=By.name("password");
    By ClickLoginButton= By.xpath("//button[@type='submit']");
    String username="Admin";
    String password="admin123";
    public aLoginPage(WebDriver driver){
        this.driver=driver;
    }
    public void EnterUsername(String username){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(UsernameInput));
        WebElement usernameLogin=driver.findElement(UsernameInput);
        usernameLogin.sendKeys(username);
    }
    public void EnterPassword(String password){
        WebElement passwrdLogin= driver.findElement(Passwordinput);
        passwrdLogin.sendKeys(password);
    }
    public void ClkLoginButton(){
        WebElement clkLoginBtn= driver.findElement(ClickLoginButton);
        clkLoginBtn.click();
    }

}
