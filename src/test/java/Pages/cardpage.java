package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class cardpage extends basepage {
    public By cardProduct = By.cssSelector(".cart h3");
    public By checkoutbtn = By.cssSelector(".totalRow button");
    public By countryplaceholder = By.cssSelector("[placeholder='Select Country']");
    public String country = "Bangladesh";
    public By CheckoutItemList = By.cssSelector(".ta-item");
    public By placeorderbtn = By.cssSelector(".btnn");
    public By confirmationMsg = By.cssSelector(".hero-primary");
    public String message = "Thankyou For The Order.";

    homePage hg = new homePage();

    public List<WebElement> cardProductList() {

        List<WebElement> cardList = getElements(cardProduct);
        return cardList;

    }


    public Boolean selectCardproduct() {
        Boolean match = cardProductList().stream().anyMatch(card -> card.getText().equalsIgnoreCase(hg.itemName));
        return match;

    }

    public List<WebElement> itemList() {

        List<WebElement> itemmList = getElements(CheckoutItemList);
        return itemmList;

    }

    public void selectACountry() {

        for (WebElement option : itemList()) {
            if (option.getText().equalsIgnoreCase(country)) {
                option.click();
                break;


            }

        }
    }

}
