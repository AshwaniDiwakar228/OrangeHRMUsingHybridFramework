
package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // tune as needed
        // Initialize fields lazily, waiting up to 10s for each element
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(how = How.NAME, using = "username")
    private WebElement email;

    @FindBy(how = How.NAME, using = "password")
    private WebElement password;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Login']")
    private WebElement loginbtn;

    // Action method
    public void loginHRM(String uname, String pass) {
        // Wait for the username field to be visible and interactable
        wait.until(ExpectedConditions.visibilityOf(email));
        email.clear();
        email.sendKeys(uname);

        wait.until(ExpectedConditions.visibilityOf(password));
        password.clear();
        password.sendKeys(pass);

        wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
    }
}
