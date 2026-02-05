package Pages;

import Library.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecruitmentPage {
    WebDriver driver;
    By RecruitmentPath= By.xpath("//span[text()='Recruitment']");
    public RecruitmentPage(WebDriver driver){
        this.driver=driver;
    }

    public void RecuitmentLinkClick(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(RecruitmentPath));
        WebElement RecruitmentClk=driver.findElement(RecruitmentPath);
        RecruitmentClk.click();

    }

}
