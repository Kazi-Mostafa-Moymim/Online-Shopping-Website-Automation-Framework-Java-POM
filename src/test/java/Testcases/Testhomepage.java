package Testcases;

import Utilities.driverSetup;
import Pages.landingPage;
import Pages.homePage;
import Pages.cardpage;
import Testcases.TestLoginpage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Testhomepage extends driverSetup {
    landingPage loginpage = new landingPage();
    homePage homepage = new homePage();
    cardpage cp = new cardpage();

    @Test
    public void usercanselectitem() throws InterruptedException {
        loginpage.logIn(loginpage.userEmail,loginpage.password);
        List<WebElement> allProductList = homepage.getProductlist();
        homepage.getProductByName(homepage.itemName);
        homepage.addToCart(homepage.itemName);
        Thread.sleep(2000);
        homepage.clickonElement(homepage.cart);
        boolean match1 = cp.selectCardproduct();
        Assert.assertTrue(match1);
        cp.clickonElement(cp.checkoutbtn);
        cp.writeOnElement(cp.countryplaceholder, cp.country);
        cp.selectACountry();
        cp.clickonElement(cp.placeorderbtn);
        String msg = cp.getElementText(cp.confirmationMsg);
        Assert.assertTrue(msg.equalsIgnoreCase(cp.message));

    }


}
