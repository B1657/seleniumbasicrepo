package Tests;

import Library.TestBase;
import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class aLoginTest extends TestBase {
    String VacancyName="QA Test";   //remove after having xml file
    String username="Admin";
    String password="admin123";
    String description="Prepare detailed٫ comprehensive and well-structured test plans and test cases\n" +
            "Review requirements٫ specifications and technical design documents to provide timely and meaningful feedback\n" +
            "Plan and coordinate testing activities٫ thoroughly identifying and documenting bugs";
    String ManagerName="bala";
    String NumberOfPosition="1";
    String HRManager="bala ravi";
    @Test
    public void LoginPageLoadingTest(){
        aLoginPage lp=new aLoginPage(driver);

        lp.EnterUsername(username);
        lp.EnterPassword(password);
        lp.ClkLoginButton();

        //XML will be generated at the last. So, to run all test case together for now will be done in this class.


       // DashBoardPage dp=new DashBoardPage(driver);
       // Assert.assertTrue(dp.isProfilePictureLoaded(),"Profile picture not visible");


        RecruitmentPage rp=new RecruitmentPage(driver);
        rp.RecuitmentLinkClick();


        VacancyPage vp=new VacancyPage(driver);
        vp.VacancyLinkClick();
        vp.AddButtonClick();
        vp.AddVacancyName(VacancyName);
        vp.JobTitleDropDown();
        vp.EnterDataOnDescriptionBox(description);
        vp.AddHiringManagerName(ManagerName);
        vp.NumOfPosition(NumberOfPosition);
        vp.SaveButtonClick();
        rp.RecuitmentLinkClick();
        vp.VerifyVacancyAdded();
        vp.VerifyMyRecord();

        //VerifyvacancyPage verifySuccessMsg=new VerifyvacancyPage(driver);
       // verifySuccessMsg.VerifysuccessPopupMessage();
    }
}
