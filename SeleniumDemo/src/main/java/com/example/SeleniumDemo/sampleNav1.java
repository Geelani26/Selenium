package com.example.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class  sampleNav1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.shoppersstack.com/user-signin");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='Email' or @id='Email']"))
        );
        emailField.sendKeys("gee@gmail.com");

        // enter password
        WebElement passwordField = driver.findElement(By.xpath("//input[@name='Password' or @id='Password']"));
        passwordField.sendKeys("Geel@123");

        // click login button
        WebElement loginButton = driver.findElement(By.xpath("//button[@id='Login' or @name='Login']"));
        loginButton.click();
        System.out.println("Login button clicked...");

        // wait until home page loads
        wait.until(ExpectedConditions.urlContains("shoppersstack.com"));
        System.out.println("Login successful! Home page loaded.");

        // navigate to men's section
        driver.get("https://shoppersstack.com/men");
        System.out.println("Navigated to Men's section successfully!");

        // small pause to see page
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}
