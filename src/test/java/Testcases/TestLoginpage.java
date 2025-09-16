package Testcases;

import Utilities.driverSetup;
import Pages.landingPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestLoginpage extends driverSetup {

    landingPage loginpage = new landingPage();


    @Test
    public void Usercanlogwithvalidcredentials()
    {
        loginpage.logIn(loginpage.userEmail,loginpage.password);
        Assert.assertEquals(loginpage.getPageTitle(),loginpage.title);

    }
   @Test
    public  void loginwithinvalidcredentials() throws Exception{


        loginpage.logIn("auntu7890@gmail.com","1314404499");
        loginpage.waitForElement(loginpage.errorMsg);



        Assert.assertEquals(loginpage.getElementText(loginpage.errorMsg),"Incorrect email or password.");



   }




}
