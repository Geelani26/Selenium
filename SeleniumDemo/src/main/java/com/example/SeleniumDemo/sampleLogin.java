package com.example.SeleniumDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class sampleLogin {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.shoppersstack.com/user-signin");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='Email' or @name='Email']"))
        );
        emailField.sendKeys("gee@gmail.com");

        WebElement passwordField = driver.findElement(By.xpath("//input[@id='Password' or @name='Password']"));
        passwordField.sendKeys("Geel@123");

        WebElement loginButton = driver.findElement(By.xpath("//button[@id='Login' or @name='Login']"));
        loginButton.click();
        System.out.println("Login button clicked...");

        wait.until(ExpectedConditions.urlContains("shoppersstack.com"));
        System.out.println("Login successful!");

        driver.get("https://shoppersstack.com/men");
        System.out.println("Navigated to Men's section successfully!");

        driver.quit();
    }
}
