package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        // Configura el driver antes de cada test
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
    }

    @Test
    void testSearchInGoogle() {
        // abrimos la pagina
        loginPage.open();

        // agregamos los valores de los campos
        loginPage.addFields("Angelo", "angel@gmail.com");

        // verificamos si ya estamos dentro de la nueva url
        String urlEsperada = "https://yulito.github.io/web_test/#/profile"; // Ajusta según la URL real

        // Obtenemos la URL actual
        String urlActual = loginPage.getCurrentUrl();

        // Validamos
        assertEquals(urlEsperada, urlActual, "La redirección no ocurrió a la URL esperada.");
    }

    @AfterEach
    void tearDown() {
        // Cierra el navegador después de cada test
        if (driver != null) {
            driver.quit();
        }
    }
}

/*
// Validamos que el título contenga la palabra buscada
        String texto = loginPage.getTitle();
        assertTrue(texto.equals("Perfil:"), "Se esperaba 'Perfil:' pero se obtuvo: " + texto);

        // alternativa al assertTrue para comparar valores
        assertEquals("Perfil:", texto, "El título del perfil no coincide");
 */