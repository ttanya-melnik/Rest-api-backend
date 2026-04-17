package mysya.cat.restapibackend.controller;


import io.swagger.annotations.ApiOperation;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import mysya.cat.restapibackend.domain.LoginInfo;
import mysya.cat.restapibackend.domain.UserInfo;
import mysya.cat.restapibackend.exception.InvalidUsernameException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.stream.Collectors;

/*  BankController.java — главный файл (логика API)
Это REST Controller — сюда приходят все HTTP-запросы.



@PostMapping — обрабатывает POST-запросы
@RequestBody — берёт JSON из тела запроса и превращает в объект LoginInfo
Если userName == "Tanya" → возвращает объект с текущей датой
Иначе — кидает исключение (401)


@GetMapping:
Возвращает список всех пользователей (Tanya, Olga, Ivan).
Данные хранятся просто в Map в памяти (не в базе данных — для обучения).


       */



  @RestController
  public class BankController {

    private Map<String, UserInfo> users = Map.of(
        "Tanya", UserInfo.builder().userName("Tanya").build(),
        "Olga", UserInfo.builder().userName("Olga").build(),
        "Ivan", UserInfo.builder().userName("Ivan").build());


    @PostMapping("user/login")
    @ApiOperation("авторизация")
    public UserInfo doLogin(@RequestBody LoginInfo loginInfo) {

      if (loginInfo.getUserName().equals("Tanya")) {
        return UserInfo.builder()
            .loginDate(new Date())
            .userName(loginInfo.getUserName()).build();

      } else {
        throw new InvalidUsernameException();
      }
    }

    @GetMapping("user/getAll")
    @ApiOperation("Получение всех юзеров")

    public List<UserInfo> getAllUsersInfo() {
      List<UserInfo> result = new ArrayList<>();
      for (Map.Entry<String, UserInfo> entry : users.entrySet()) {
        result.add(entry.getValue());
      }
      return users.entrySet()
          .stream()
          .map(Map.Entry::getValue)
          .collect(Collectors.toList());
    }
  }




