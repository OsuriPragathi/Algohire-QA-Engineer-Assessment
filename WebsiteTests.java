package com.algohire;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

/**
 * Three browser checks. Inspect the current site before relying on form locators;
 * this practice site may change/reset. Credentials are read from environment variables.
 */
public class WebsiteTests {
    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl = "https://automationintesting.online/";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        driver.manage().window().maximize();
    }

    @Test
    public void publicHomePageLoads() {
        driver.get(baseUrl);
        wait.until(d -> !d.getTitle().trim().isEmpty());
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("restful"),
            "Expected a recognizable public-site title; inspect title if the site branding changes.");
    }

    @Test
    public void roomsNavigationIsReachable() {
        driver.get(baseUrl);
        WebElement roomsLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(translate(normalize-space(.),'ROOMS','rooms'),'rooms')]")));
        roomsLink.click();
        wait.until(d -> d.getCurrentUrl().toLowerCase().contains("room"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("room"),
            "Rooms navigation should open the rooms area.");
    }

    @Test
    public void adminLoginRejectsInvalidCredentials() {
        String user = System.getenv("ALGOhIRE_ADMIN_USER");
        String pass = System.getenv("ALGOhIRE_ADMIN_PASSWORD");
        Assume.assumeTrue(user != null && pass != null,
            "Set ALGOhIRE_ADMIN_USER and ALGOhIRE_ADMIN_PASSWORD to the practice site's invalid test credentials.");
        driver.get(baseUrl + "admin");
        // Inspect live DOM and update these locators if the admin login form changes.
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input[name='username'], input[type='text']")));
        WebElement password = driver.findElement(By.cssSelector("input[name='password'], input[type='password']"));
        username.sendKeys(user);
        password.sendKeys(pass);
        driver.findElement(By.cssSelector("button[type='submit'], input[type='submit']")).click();
        wait.until(d -> d.getPageSource().toLowerCase().contains("invalid")
            || d.getCurrentUrl().toLowerCase().contains("admin"));
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("invalid")
            || !driver.getCurrentUrl().toLowerCase().contains("dashboard"),
            "Invalid credentials must not grant admin access.");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
