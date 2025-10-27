package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[@name=\"add-to-cart-sauce-labs-backpack\"]")
    WebElement btnaddtocart;




    @FindBy(xpath = "//a[@class=\"shopping_cart_link\"]")
    WebElement btnshoppingcart;

    @FindBy(xpath = "//div[@class=\"inventory_item_name\"]")
    WebElement productname;

    public String getProductname(){
        return productname.getText();
    }

    public void clickOnaddtocart() {
        btnaddtocart.click();
    }

    public void clickOnshoppingcartbadge() {
        btnshoppingcart.click();
    }



}
