package Tests;

import Library.TestBase;
import Pages.VacancyPage;
import org.testng.annotations.Test;

public class VacancyTest extends TestBase {
    String VacancyName="QA Tester";
    String description="Prepare detailed٫ comprehensive and well-structured test plans and test cases\n" +
            "Review requirements٫ specifications and technical design documents to provide timely and meaningful feedback\n" +
            "Plan and coordinate testing activities٫ thoroughly identifying and documenting bugs";
    String ManagerName="Bob";
    String NumberOfPosition="1";
    @Test
    public void VacancyButtonTest(){
        VacancyPage vp=new VacancyPage(driver);
        vp.VacancyLinkClick();
        vp.AddButtonClick();
        vp.AddVacancyName(VacancyName);
        vp.JobTitleDropDown();
        vp.EnterDataOnDescriptionBox(description);
        vp.AddHiringManagerName(ManagerName);
        vp.NumOfPosition(NumberOfPosition);
        vp.SaveButtonClick();
    }
}
