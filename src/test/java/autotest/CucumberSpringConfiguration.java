package autotest;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest(classes = Application.class)
public class CucumberSpringConfiguration {
    // Этот класс нужен ТОЛЬКО для конфигурации Spring контекста
    // Пустой - Spring Boot сам настраивает всё через Application.class
}