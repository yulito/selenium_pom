package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class NavItem {
    private final WebDriver driver;

    public NavItem(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://yulito.github.io/web_test/#/");
    }

    // Método genérico para hacer clic en un link por su XPath
    public void clickLink(String xpath) {
        driver.findElement(By.xpath(xpath)).click();
    }

    // Método para obtener el texto del H2 según el XPath dinámico
    public String getHeaderText(String h2Xpath) {
        return driver.findElement(By.xpath(h2Xpath)).getText();
    }
}