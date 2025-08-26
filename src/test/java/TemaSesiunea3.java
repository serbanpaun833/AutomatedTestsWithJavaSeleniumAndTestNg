import org.openqa.selenium.Alert;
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

public class TemaSesiunea3 {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void AutomatizareFormular(){
        driver.get("https://apps.qualiadept.eu/yumi-form/");
//        WebElement firstName = driver.findElement(By.xpath("//*[@id=\"firstName\"]"));
//        WebElement lastName = driver.findElement(By.xpath("//*[@id=\"lastName\"]"));
//        WebElement email = driver.findElement(By.xpath("//*[@id=\"userEmail\"]"));
//        WebElement mobile = driver.findElement(By.xpath("//*[@id=\"userNumber\"]"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"firstName\"]"))).sendKeys("Serban");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"lastName\"]"))).sendKeys("Paun");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"userEmail\"]"))).sendKeys("serban_fzr@yahoo.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"userNumber\"]"))).sendKeys("0747117707");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"male\"]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"sports\"]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"currentAddress\"]"))).sendKeys("Amurgului 8A");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"studentForm\"]/div[11]/button"))).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
//        WebElement popup = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), "Form submitted! Check the console for the data.");
        alert.dismiss();
    }

    @AfterMethod
    public void teardown(){
        if (driver != null)
            driver.quit();
    }
}
