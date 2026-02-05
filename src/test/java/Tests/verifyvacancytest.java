package Tests;

import Library.TestBase;
import Pages.VerifyvacancyPage;
import org.testng.annotations.Test;

public class verifyvacancytest extends TestBase {
    @Test

    public void VerifySuccesspopupmessageBox(){
        VerifyvacancyPage verifysuccessmsg=new VerifyvacancyPage(driver);
        verifysuccessmsg.VerifysuccessPopupMessage();
    }

}
