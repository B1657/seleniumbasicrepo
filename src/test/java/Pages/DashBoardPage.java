package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DashBoardPage {
    WebDriver driver;
    By profilePicture=By.xpath("//img[@class='oxd-userdropdown-img']");
    public DashBoardPage(WebDriver driver){
        this.driver=driver;
    }
    public boolean isProfilePictureLoaded() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement profilePhoto = wait.until(ExpectedConditions.visibilityOfElementLocated(profilePicture));
            return profilePhoto.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
