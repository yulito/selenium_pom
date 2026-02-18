package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Elementos
    private final By username = By.id("username");
    private final By email = By.id("email");
    private final By submit = By.xpath("//*[@id=\"loginForm\"]/button");
    //private final By textProfile = By.tagName("h2");

    // Acciones
    public void open() {
        driver.get("https://yulito.github.io/web_test/#/");
    }

    public void addFields(String name, String mail) {
        driver.findElement(this.username).sendKeys(name);
        driver.findElement(this.email).sendKeys(mail);
        driver.findElement(this.submit).submit();
    }

    // obtenemos la url actual
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /*
    public String getTitle() {
        String titleText = driver.findElement(this.textProfile).getText();
        return titleText;
    }*/
}
