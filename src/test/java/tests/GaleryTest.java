package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.GaleryPage;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GaleryTest {
    private WebDriver driver;
    private GaleryPage obj;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    void testAllOptionSelect() {
        GaleryPage galeryPage = new GaleryPage(driver);
        galeryPage.open();

        // Mapeamos: Nombre visible -> Cantidad esperada
        Map<String, Integer> tests = new LinkedHashMap<>();
        tests.put("Todas las Categorías", 12);
        tests.put("Naturaleza", 4);
        tests.put("Espacial", 5);
        tests.put("Ciudad", 3);

        for (Map.Entry<String, Integer> entry : tests.entrySet()) {
            String category = entry.getKey();
            int expected = entry.getValue();

            // Acción: Seleccionar por texto
            galeryPage.selectCategory(category);

            // Verificación con WebDriverWait interno
            int actual = galeryPage.getImagesCount(expected);

            System.out.println("Validado: " + category + " | Encontrados: " + actual);

            assertTrue(actual == expected,
                    "Fallo en '" + category + "'. Se esperaba " + expected + " pero hay " + actual);
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}
