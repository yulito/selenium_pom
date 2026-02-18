package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.NavItem;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavItemTest {
    private WebDriver driver;
    private NavItem navItem;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        navItem = new NavItem(driver);
    }

    @Test
    void testAllNavigationLinks() throws InterruptedException {
        navItem.open();

        // Definimos los links y qué H2 deben mostrar (Link XPath -> H2 XPath -> Texto Esperado)
        // Usamos LinkedHashMap para mantener el orden de inserción
        Map<String, String[]> testData = new LinkedHashMap<>();

        // Datos: { "XPath del Link", {"XPath del H2", "Texto Esperado"} }
        testData.put("/html/body/div/header/div[2]/nav/ul/li[1]/a", new String[]{"//*[@id='loginForm']/h2", "Iniciar Sesión"});
        testData.put("/html/body/div/header/div[2]/nav/ul/li[2]/a", new String[]{"//*[@id='main-box']/h2", "Acerca de:"});
        testData.put("/html/body/div/header/div[2]/nav/ul/li[3]/a", new String[]{"//*[@id='main-box']/h2", "Galería:"});

        // El Loop mágico
        for (Map.Entry<String, String[]> entry : testData.entrySet()) {
            String linkXpath = entry.getKey();
            String h2Xpath = entry.getValue()[0];
            String expectedText = entry.getValue()[1];

            // 1. Clic en el link
            navItem.clickLink(linkXpath);

            // 2. Pausa visual de 2 segundos (como pediste)
            Thread.sleep(2000);

            // 3. Validación
            String actualText = navItem.getHeaderText(h2Xpath);
            assertTrue(actualText.contains(expectedText),
                    "Error en link " + linkXpath + ". Se esperaba: " + expectedText + " pero se halló: " + actualText);

            System.out.println("Validado con éxito: " + expectedText);
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}