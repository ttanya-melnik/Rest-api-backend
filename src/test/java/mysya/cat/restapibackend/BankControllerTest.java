package mysya.cat.restapibackend;

import io.restassured.RestAssured;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import mysya.cat.restapibackend.domain.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


/* Автотест — BankControllerTest.java
@SpringBootTest — запускает настоящий сервер перед тестом (на порту 8080)
RestAssured — популярная библиотека для тестирования REST API (очень удобная)

Что делает тест:

Делает GET-запрос на /user/getAll
Проверяет, что статус код = 200
Превращает ответ в массив UserInfo[]
Ищет пользователя "Tanya"
Выводит его в консоль

*/



@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class BankControllerTest {
  static {
    RestAssured.baseURI = "http://localhost:8080";
  }

  @Test
  void bankControllerTest() {
    UserInfo[] userInfos = RestAssured.given()
        .baseUri("http://localhost:8080")
        .get("/user/getAll")
        .then()
        .statusCode(200)
        .extract()
        .as(UserInfo[].class);

    Stream.of(userInfos)
        .filter(userInfo -> userInfo.getUserName().equals("Tanya"))
        .peek(userInfo -> System.out.println(userInfo.getUserName()))
        .map(userInfo -> userInfo.toString())
        .collect(Collectors.toList());
  }
  }

