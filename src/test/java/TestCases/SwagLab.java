package TestCases;

import BaseClass.BaseClass;
import Pages.HomePage;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SwagLab extends BaseClass {

    @Test(priority = 1)
    public void TC_001_Login() {

        LoginPage lp = new LoginPage(wd);

        lp.insertUsername("standard_user");
        lp.insertPassword("secret_sauce");
        lp.clickLogin();

        String actualTitle = wd.getTitle();
        String expectedTitle = "Swag Labs";

        Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");
        System.out.println("Title verified successfully: " + actualTitle);

    }

    @Test(priority = 2, dependsOnMethods = {"TC_001_Login"})
    public void TC_002_AddtoCart(){
        HomePage hp =  new HomePage(wd);
        hp.clickOnaddtocart();
        hp.clickOnshoppingcartbadge();
        String ActualName = "Sauce Labs Backpack";

        Assert.assertEquals(ActualName, hp.getProductname(), "Wrong product added");
        System.out.println("Product verified successfully: " + ActualName);


    }
}
