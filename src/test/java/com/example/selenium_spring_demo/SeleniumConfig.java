package com.example.selenium_spring_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.github.bonigarcia.wdm.WebDriverManager;

@Configuration
public class SeleniumConfig {

    @Bean
    public WebDriver webDriver() {
        // WebDriverManager se encarga de descargar y configurar el binario correcto de ChromeDriver
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }
}
