package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select; // Importante para menús desplegables
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class GaleryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // 1. Localizador exacto basado en tu JS: item-card
    private final By imageCards = By.className("item-card");
    // Localizador del select
    private final By filterSelect = By.id("filter-select");

    public GaleryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://yulito.github.io/web_test/#/galery");
    }

    // 2. Método profesional para seleccionar categorías
    public void selectCategory(String categoryName) {
        WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(filterSelect));
        Select dropdown = new Select(selectElement);
        dropdown.selectByVisibleText(categoryName);
    }

    public int getImagesCount(int expectedCount) {
        try {
            // Espera a que el número de elementos coincida con lo esperado
            wait.until(ExpectedConditions.numberOfElementsToBe(imageCards, expectedCount));
        } catch (Exception e) {
            // Si falla la espera, imprimimos para depurar
            System.out.println("No se alcanzó la cantidad esperada de: " + expectedCount);
        }
        return driver.findElements(imageCards).size();
    }
}