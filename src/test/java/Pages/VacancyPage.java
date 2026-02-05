package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class VacancyPage {
    WebDriver driver;

    By AddVacancy=By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"); //green add button
    By VacancyButtonLocator= By.xpath("//a[text()='Vacancies']"); //vacancy button right to candidates on top

    By VacancynameBoxlocator=By.xpath("//label[text()='Vacancy Name']/following::input[contains(@class,'oxd-input')][1]");
    String VacancyName="QA Tester";
    By JobTitleDropDownLocator=By.xpath("//div[@class='oxd-select-text--after']");
    By DropDownSelectQALead=By.xpath("//span[text()='QA Engineer']");   //div[@class='oxd-grid-3 orangehrm-full-width-grid']//div[4]

    By VacancyDescriptionBoxLocator=By.xpath("//*[@placeholder='Type description here']");
    String description="Prepare detailed٫ comprehensive and well-structured test plans and test cases\n" +
            "Review requirements٫ specifications and technical design documents to provide timely and meaningful feedback\n" +
            "Plan and coordinate testing activities٫ thoroughly identifying and documenting bugs";
    By HiringManagerNameLocator=By.xpath("//input[@placeholder='Type for hints...']");
    By HiringmanagernameSearchLocator=By.xpath("//span[text()='bala kumar ravi']");
    String ManagerName="bala";

    By NumberOfPositionsLocator=By.xpath("//label[text()='Number of Positions']/following::input[@class='oxd-input oxd-input--active']");
    String NumberOfPosition="1";

    By ClicksaveButton=By.xpath("//button[@type='submit']");
    By VerifyrecordInTable=By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']/following::div[text()='bala ravi']");
    String HRManager="bala ravi";

    public VacancyPage(WebDriver driver){
        this.driver=driver;
    }
    public void VacancyLinkClick(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(VacancyButtonLocator));
        WebElement VacancyBtnClick=driver.findElement(VacancyButtonLocator);
        VacancyBtnClick.click();
    }
    public void AddButtonClick(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(AddVacancy));
        WebElement AddBtnClk= driver.findElement(AddVacancy);
        AddBtnClk.click();
    }

    public void AddVacancyName(String VacancyName){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(VacancynameBoxlocator));
        WebElement AddVacancyTitle= driver.findElement(VacancynameBoxlocator);
        AddVacancyTitle.sendKeys(VacancyName);

    }

    public void JobTitleDropDown(){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(JobTitleDropDownLocator));
        WebElement ClickDropDownIcon= driver.findElement(JobTitleDropDownLocator);
        ClickDropDownIcon.click();
        wait.until(ExpectedConditions.elementToBeClickable(DropDownSelectQALead));
        WebElement ClickQAEngineerOption= driver.findElement(DropDownSelectQALead);
        ClickQAEngineerOption.click();

    }

    public void EnterDataOnDescriptionBox(String description){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(VacancyDescriptionBoxLocator));
        WebElement AddDescription= driver.findElement(VacancyDescriptionBoxLocator);
        AddDescription.sendKeys(description);

    }

    public void AddHiringManagerName(String ManagerName){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HiringManagerNameLocator));
        WebElement AddName=driver.findElement(HiringManagerNameLocator);
        AddName.sendKeys(ManagerName);

        WebElement ClickName=wait.until(ExpectedConditions.elementToBeClickable(HiringmanagernameSearchLocator));
        ClickName.click();

    }
    public void NumOfPosition(String NumberOfPosition){
        WebElement AddName=driver.findElement(NumberOfPositionsLocator);
        AddName.sendKeys(NumberOfPosition);
    }

    public void SaveButtonClick(){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement ClickSaveBtn=wait.until(ExpectedConditions.elementToBeClickable(ClicksaveButton));
        ClickSaveBtn.click();
    }

    public void VerifyVacancyAdded(){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement VacancyBtnClick=wait.until(ExpectedConditions.elementToBeClickable(VacancyButtonLocator));
        VacancyBtnClick.click();
    }

    public void VerifyMyRecord(){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
        WebElement RecordVerification=wait.until(ExpectedConditions.visibilityOfElementLocated(VerifyrecordInTable));
        Assert.assertEquals(RecordVerification.getText(),HRManager,"Not displayed");


    }


}
