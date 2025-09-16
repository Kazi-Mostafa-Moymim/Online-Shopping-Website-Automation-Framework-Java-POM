package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class homePage extends basepage {
    public String itemName = "ZARA COAT 3";
    public String url = "https://rahulshettyacademy.com/client/#/dashboard/dash";
    public By logo = By.xpath("//h3[normalize-space()='Automation']");
    public By home = By.xpath("//button[normalize-space()='HOME']");
    public By order = By.xpath("//button[normalize-space()='ORDERS']");
    public By cart = By.xpath("//button[@routerlink='/dashboard/cart']");
    public By signOutBtn = By.xpath("//button[normalize-space()='Sign Out']");
    public By products = By.className("mb-3");
    public By cardbtn = By.cssSelector(".card-body button:last-of-type");
    public By ang = By.cssSelector("#toast-container");
    //public  By spinner = By.cssSelector(".ng-animating");
    @FindBy(css = ".ng-animating")
    WebElement spinner;

    //@FindBy(css = ".mb-3")
    //List<WebElement>productss;
    // public List<WebElement> getProductlist(){
    // waitForElement(products);
    // return productss;
    // }
    public List<WebElement> getProductlist() {
        waitForElement(products);
        List<WebElement> list = getElements(products);
        return list;
    }

    public WebElement getProductByName(String itemName) {
        waitForElement(products);
        WebElement prod = getProductlist().stream().filter(product ->
                product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(itemName)).findFirst().orElse(null);
        return prod;
    }

    public void addToCart(String itemName) {
        WebElement item = getProductByName(itemName);
        item.findElement(cardbtn).click();
        waitForElement(ang);
        //waitForInvisible(spinner);

    }


}
