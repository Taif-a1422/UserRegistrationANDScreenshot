package task45;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserRegistrationANDScreenshot {

    private void takeFullPageScreenshot(WebDriver driver, String name) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/" + name + ".png");
        dest.getParentFile().mkdirs();
        FileHandler.copy(src, dest);
    }

    private void takeElementScreenshot(WebElement element, String name) throws IOException {
        File src = element.getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/" + name + ".png");
        dest.getParentFile().mkdirs();
        FileHandler.copy(src, dest);
    }

    @Test
    public void userRegistrationAndScreenshot() throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        try {
            // 1. Navigate to homepage
            driver.get("https://claruswaysda.github.io/homepage.html");
            takeFullPageScreenshot(driver, "homepage_" + timestamp);

            // 2. Register a user
            driver.findElement(By.xpath("//*[@class='fa-regular fa-user']")).click();
            driver.findElement(By.xpath("//*[.='Register']")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@name='ssn']")).sendKeys("123");
            driver.findElement(By.id("first-name")).sendKeys("AB");
            driver.findElement(By.id("last-name")).sendKeys("C");
            driver.findElement(By.id("address")).sendKeys("123 Street");
            driver.findElement(By.id("phone")).sendKeys("1234567890");
            driver.findElement(By.id("username")).sendKeys("ABC2025");
            driver.findElement(By.id("email")).sendKeys("ABC@gmail.com");
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("confirm-password")).sendKeys("Test@1234");
            Thread.sleep(2000);
            takeFullPageScreenshot(driver, "registration_form_" + timestamp);
            driver.findElement(By.xpath("//button[@class='button']")).click();
            Thread.sleep(2000);
            takeFullPageScreenshot(driver, "registration_success_" + timestamp);

            // 3. Sign in with the registered user
            driver.findElement(By.xpath("//*[@class='login-button']")).click();
            driver.findElement(By.id("username")).sendKeys("ABC2025");
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            Thread.sleep(2000);
            takeFullPageScreenshot(driver, "login_form_" + timestamp);
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(2000);
            takeFullPageScreenshot(driver, "login_success_" + timestamp);

            // 4. Take 'Celebrate Login' button's screenshot
            WebElement celebrateLogin = driver.findElement(By.id("clickMeButton"));
            takeElementScreenshot(celebrateLogin, "celebrate_login_button_" + timestamp);

            // 5. Click 'Celebrate Login' and capture confetti screenshot
            celebrateLogin.click();
            Thread.sleep(2000);
            takeFullPageScreenshot(driver, "confetti_page_" + timestamp);

        } finally {
            driver.quit();
        }
    }
}