package Library;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class TestBase {

    String Website=" https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    protected WebDriver driver;
    @BeforeTest
    public void Setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(Website);
    }@AfterTest
    public void TearDown(){
        driver.quit();
    }
}
