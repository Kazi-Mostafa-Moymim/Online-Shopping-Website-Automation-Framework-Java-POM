package Pages;

import org.openqa.selenium.By;

public class landingPage extends basepage {
    public String url = "https://rahulshettyacademy.com/client/#/auth/login";
    public String title = "Let's Shop";
    public String userEmail = "auntu789@gmail.com";
    public String password = "1314404499";
    public By userInput = By.xpath("//input[@id='userEmail']");
    public By passwordInput = By.xpath("//input[@id='userPassword']");
    public By loginBtn = By.xpath("//input[@id='login']");
    public By forgetPassword = By.cssSelector(" .forgot-password-link");
    public By register = By.xpath("//p[@class='login-wrapper-footer-text']");
    public By errorMsg = By.xpath("//div[@aria-label='Incorrect email or password.']");

    public void logIn( String email, String pass    ) {
        loadAPage(url);
        writeOnElement(userInput, email);
        writeOnElement(passwordInput, pass);
        clickonElement(loginBtn);

    }



}
