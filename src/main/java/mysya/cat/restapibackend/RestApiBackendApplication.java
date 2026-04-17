package mysya.cat.restapibackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.json.JsonMapper;

/* RestApiBackendApplication.java — главный класс
   Точка входа в приложение.
   @SpringBootApplication — волшебная аннотация, которая говорит Spring:

Это Spring Boot приложение
Ищи все контроллеры, сервисы и конфиги автоматически



Дополнительно:

jacksonMapper() — настраивает, чтобы JSON использовал snake_case (например user_name вместо userName)
api() — включает Swagger
(красивую документацию API, которую можно открыть в браузере по адресу http://localhost:8080/swagger-ui.html)

                                  */


@SpringBootApplication
public class RestApiBackendApplication {

  public static void main(String[] args) {
    SpringApplication.run(RestApiBackendApplication.class, args);
  }


  @Bean
  public JsonMapper jacksonMapper() {
    return JsonMapper.builder()
        .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
        .build();
  }


  @Bean
  public Docket api() {
    return new Docket(DocumentationType.SWAGGER_2)
        .select()
        .apis(RequestHandlerSelectors.any())
        .paths(PathSelectors.any())
        .build();
  }

}
