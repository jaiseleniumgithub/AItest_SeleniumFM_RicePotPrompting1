package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class InvalidLoginTest {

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
    public void verifyLoginWithInvalidUsername() throws Exception {
        try {
            loginPage.performLogin("invalid.user@test.com", "ValidPassword123!");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for invalid username");
        } catch (Exception e) {
            Assert.fail("Invalid username test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyLoginWithInvalidPassword() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("valid.user@salesforce.com", "WrongPassword123!");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for invalid password");
        } catch (Exception e) {
            Assert.fail("Invalid password test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifyLoginWithEmptyUsername() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("", "ValidPassword123!");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for empty username");
        } catch (Exception e) {
            Assert.fail("Empty username test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void verifyLoginWithEmptyPassword() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("valid.user@salesforce.com", "");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for empty password");
        } catch (Exception e) {
            Assert.fail("Empty password test failed: " + e.getMessage());
        }
    }

    @Test(priority = 5)
    public void verifyLoginWithEmptyCredentials() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("", "");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for empty credentials");
        } catch (Exception e) {
            Assert.fail("Empty credentials test failed: " + e.getMessage());
        }
    }

    @Test(priority = 6)
    public void verifyLoginWithInvalidEmailFormat() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("invalidemailformat", "ValidPassword123!");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for invalid email format");
        } catch (Exception e) {
            Assert.fail("Invalid email format test failed: " + e.getMessage());
        }
    }

    @Test(priority = 7)
    public void verifyLoginWithSQLInjection() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("admin' OR '1'='1", "admin' OR '1'='1");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for SQL injection attempt");
        } catch (Exception e) {
            Assert.fail("SQL injection test failed: " + e.getMessage());
        }
    }

    @Test(priority = 8)
    public void verifyLoginWithSpecialCharacters() throws Exception {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
            loginPage.performLogin("user@#$%^&*.com", "Pass@#$%^&*()");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorContainerDisplayed(),
                    "Error message not displayed for special characters");
        } catch (Exception e) {
            Assert.fail("Special characters test failed: " + e.getMessage());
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
