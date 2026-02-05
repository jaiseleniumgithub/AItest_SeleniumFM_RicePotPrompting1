package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class ValidLoginTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://login.salesforce.com/?locale=in";

    @BeforeTest
    public void setup() throws Exception {
        try {
            // WebDriverManager.chromedriver().setup();
            WebDriverManager.edgedriver().setup();
            // driver = new ChromeDriver();
            driver = new EdgeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
        } catch (Exception e) {
            throw new Exception("Setup failed: " + e.getMessage());
        }
    }

    @Test(priority = 1)
    public void verifyLoginPageElementsDisplayed() throws Exception {
        try {
            Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), "Username field is not displayed");
            Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed");
            Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button is not displayed");
        } catch (Exception e) {
            Assert.fail("Login page elements verification failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyLoginWithValidCredentials() throws Exception {
        try {
            loginPage.performLogin("valid.user@salesforce.com", "ValidPassword123!");
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login.salesforce.com"), "Login failed - still on login page");
        } catch (Exception e) {
            Assert.fail("Valid login test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifyLoginWithRememberMeEnabled() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLoginWithRememberMe("valid.user@salesforce.com", "ValidPassword123!");
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login.salesforce.com"), "Login with remember me failed");
        } catch (Exception e) {
            Assert.fail("Login with remember me test failed: " + e.getMessage());
        }
    }

    @AfterTest
    public void teardown() throws Exception {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            throw new Exception("Teardown failed: " + e.getMessage());
        }
    }
}
