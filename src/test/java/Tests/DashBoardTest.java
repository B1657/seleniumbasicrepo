package Tests;

import Library.TestBase;
import Pages.DashBoardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashBoardTest extends TestBase {
    @Test

    public void VerifyDashBoardProfilePicture(){
        DashBoardPage dp=new DashBoardPage(driver);
        Assert.assertTrue(dp.isProfilePictureLoaded(),"Profile picture not visible");
    }

}
