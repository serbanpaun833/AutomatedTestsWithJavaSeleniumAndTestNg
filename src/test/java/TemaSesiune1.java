import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TemaSesiune1 {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        System.out.println("Rulam metoda de setup: ");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testTitluEmag(){
        System.out.println("Rulam test pentru titlu Emag: ");
        driver.get("https://www.emag.ro/");
        String titluBrowser = driver.getTitle();
        String titluAsteptat = "eMAG.ro - Căutarea nu se oprește niciodată";
        Assert.assertTrue(titluBrowser.equals(titluAsteptat), "Titlul paginii Emag nu coincide!");
    }

    @Test
    public void testUrlImdb(){
        System.out.println("Rulam test pentru Url Imdb: ");
        driver.get("https://www.imdb.com/");
//        String urlBrowser = driver.getCurrentUrl();
        String urlContine = "imdb.com";
//        Assert.assertTrue(urlBrowser.contains(urlContine), "Url-ul paginii Imdb nu contine imdb.com!");
        Assert.assertTrue(driver.getCurrentUrl().contains("imdb.com"), "Url-ul paginii Imdb nu contine imdb.com!");
    }

    @AfterMethod
    public void tearDown(){
        System.out.println("Rulam metoda TearDown: ");
        if (driver != null) {
            driver.quit();
        }
    }
}
