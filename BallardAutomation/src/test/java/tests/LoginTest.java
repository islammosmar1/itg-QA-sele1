package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void sett() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testLogin() throws InterruptedException {

        driver.get("https://www.demoblaze.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement logo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nava"))
        );
        Assert.assertTrue(logo.isDisplayed(), "Logo is NOT displayed!");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login2"))
        );
        loginBtn.click();

        WebElement welcomeText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("logInModalLabel"))
        );
        Assert.assertEquals(welcomeText.getText(), "Log in");

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))
        );
        emailField.sendKeys("islam.mosmar");

        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword"))
        );
        passwordField.sendKeys("Islam123");
        Thread.sleep(3000);

        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Log in']")
                )
        );




        loginButton.click();

        WebElement welcomeUser = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser"))
        );

        Assert.assertTrue(welcomeUser.getText().contains("Welcome"),
                "Welcome text not found!");

        Assert.assertTrue(welcomeUser.getText().contains("islam.mosmar"),
                "Username does not match!");
    }

    @AfterMethod
    public void tearDown() {
//        driver.quit();
    }
}
