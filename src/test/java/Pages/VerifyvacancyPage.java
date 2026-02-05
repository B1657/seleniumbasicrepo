package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class VerifyvacancyPage {
    By successPopup = By.xpath("//div[contains(@class,'oxd-toast--success')]");
    WebDriver driver;
    public VerifyvacancyPage(WebDriver driver){
        this.driver=driver;
    }
    public void VerifysuccessPopupMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup));
    }
}
