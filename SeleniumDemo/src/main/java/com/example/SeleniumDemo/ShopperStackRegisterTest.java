package com.example.SeleniumDemo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class ShopperStackRegisterTest {
    public static void main(String[] args) {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        // Open Shopper Login Page
        driver.get("https://www.shoppersstack.com/user-signin");

        // Click on "Create Account"
//        WebElement createAccountBtn = driver.findElement(By.xpath("//button[contains(text(),'Create Account')]"));
//        createAccountBtn.click();
//
//        // Wait for Registration Page to Load
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.urlContains("signup"));
//
//        // Fill Registration Form
//        driver.findElement(By.name("firstName")).sendKeys("Geelani");
//        driver.findElement(By.name("lastName")).sendKeys("J");
//        driver.findElement(By.xpath("//label[text()='Male']")).click();
//        driver.findElement(By.name("phone")).sendKeys("9876543210");
//        driver.findElement(By.name("email")).sendKeys("geelani@example.com");
//        driver.findElement(By.name("password")).sendKeys("Password@123");
//        driver.findElement(By.name("confirmPassword")).sendKeys("Password@123");
//
//        // Agree to Terms & Conditions
//        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
//
//        // Click on Register Button
//        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
//
//        // Optional: Wait and confirm registration success (example check)
//        wait.until(ExpectedConditions.urlContains("user-signin"));
//
//        System.out.println("Registration test completed successfully!");
//
//        // Close Browser
        driver.quit();
    }
}
