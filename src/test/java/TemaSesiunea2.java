import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TemaSesiunea2 {
    private WebDriver driver;

    @BeforeMethod
    public void setup(){
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    }

    @Test
    public void testLoginCuSucces(){
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement buton = driver.findElement(By.cssSelector("button"));
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        buton.click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/secure"));
        WebElement mesaj = driver.findElement(By.id("flash"));
        Assert.assertEquals(mesaj.getText(),"You logged into a secure area!\n×");
    }

    @Test
    public void testLoginCuSuccesXPath(){
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
        WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        WebElement buton = driver.findElement(By.xpath("//*[@id=\"login\"]/button/i"));
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        buton.click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/secure"));
        WebElement mesaj = driver.findElement(By.id("flash"));
        Assert.assertEquals(mesaj.getText(),"You logged into a secure area!\n×");
    }

    @Test
    public void TestLoginEsuat(){
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement buton = driver.findElement(By.cssSelector("button"));
        username.sendKeys("tomsmith");
        password.sendKeys("WrongPassword!");
        buton.click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/login"));
    }

    @AfterMethod
    public void teardown(){
        if (driver != null)
            driver.quit();
    }

}
