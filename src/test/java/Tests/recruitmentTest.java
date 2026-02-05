package Tests;

import Library.TestBase;
import Pages.RecruitmentPage;
import org.testng.annotations.Test;

public class recruitmentTest extends TestBase {
    @Test
    public void RecruitmentClickTest(){
        RecruitmentPage rp=new RecruitmentPage(driver);
        rp.RecuitmentLinkClick();
    }
}
