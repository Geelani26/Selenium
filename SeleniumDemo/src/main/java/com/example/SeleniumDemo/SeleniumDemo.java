package com.example.SeleniumDemo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SeleniumDemo {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        try {
            // Step 1: Open site
            driver.get("https://uatcirce.sirc.sa/");
            System.out.println("✅ Website opened");

            // Step 2: Click top-right LOGIN button
            WebElement loginTopBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'LOGIN') or contains(text(),'Login')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginTopBtn);
            System.out.println("✅ Login popup opened");

            // Step 3: Enter credentials
            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@placeholder,'mobile number') or contains(@placeholder,'Email')]")));
            username.sendKeys("selleradmin@sirc.sa");

            WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@placeholder='Enter your Password']")));
            password.sendKeys("Max*Run#Sky9");

            // Step 4: Click Login button automatically
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Login']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);
            System.out.println("✅ Login button clicked");

            // Step 5: Wait for login to complete (URL or user indicator)
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/web/sirc/"),
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(text(),'Dashboard') or contains(text(),'Welcome')]"))
            ));
            System.out.println("✅ Logged in successfully!");

            // Step 6: Now go to marketplace
            driver.navigate().to("https://uatcirce.sirc.sa/web/sirc/marketplace");
            wait.until(ExpectedConditions.urlContains("/marketplace"));
            System.out.println("✅ Successfully opened Marketplace page!");

            Thread.sleep(5000); // Optional to see the page

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
