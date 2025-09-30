package com.example.selenium_spring_demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LoginPageTest {

    @Autowired
    private WebDriver driver;

    @Test
    void testLoginWithValidCredentials() {
        // Abre Google como ejemplo de prueba
        driver.get("https://www.google.com");

        // Imprime el título de la página
        System.out.println("Título de la página: " + driver.getTitle());

        // Aquí iría tu lógica real de login
        // Ejemplo: localizar inputs, enviar credenciales, verificar resultados, etc.
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit(); // Cierra el navegador después de cada prueba
        }
    }
}

