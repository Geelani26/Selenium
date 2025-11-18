package com.example.SeleniumDemo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class linked_in {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://www.linkedin.com/login");

            driver.findElement(By.id("username"))
                    .sendKeys("mohammedbasha0196@gmail.com");

            driver.findElement(By.id("password"))
                    .sendKeys("Esquare@123");

            driver.findElement(By.xpath("//button[@type='submit']")).click();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@placeholder,'Search')]")
            ));
            searchBar.sendKeys("python full developer");
            searchBar.sendKeys(Keys.ENTER);

            WebElement peopleTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[text()='People' or normalize-space()='People']")));
            peopleTab.click();

            System.out.println("Clicked PEOPLE tab successfully!");

            WebElement firstProfile = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//li[contains(@class,'reusable-search__result')]//a)[1]")
            ));

            firstProfile.click();
            System.out.println("Opened first profile!");
            Thread.sleep(3000);
            String name = "";
            String location = "";
            String jobTitle = "";
            String company = "";
            String education = "";
            String followers = "";

            try {
                name = driver.findElement(By.xpath("//h1")).getText();
            } catch (Exception ignored) {}

            try {
                location = driver.findElement(By.xpath("//span[contains(@class,'text-body-small')]"))
                        .getText();
            } catch (Exception ignored) {}

            try {
                jobTitle = driver.findElement(By.xpath("//div[contains(@class,'text-body-medium')]"))
                        .getText();
            } catch (Exception ignored) {}

            try {
                company = driver.findElement(By.xpath("//a[contains(@href,'/company/')]"))
                        .getText();
            } catch (Exception ignored) {}

            try {
                education = driver.findElement(By.xpath("//a[contains(@href,'/school/')]"))
                        .getText();
            } catch (Exception ignored) {}

            try {
                followers = driver.findElement(By.xpath("//span[contains(text(),'connections')]"))
                        .getText();
            } catch (Exception ignored) {}


            System.out.println("\n===== PROFILE DETAILS =====");
            System.out.println("Name      : " + name);
            System.out.println("Location  : " + location);
            System.out.println("Job Title : " + jobTitle);
            System.out.println("Company   : " + company);
            System.out.println("Education : " + education);
            System.out.println("Followers : " + followers);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
