package mysya.cat.restapibackend.domain;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

/* Пакет domain — модели данных (DTO)
Это POJO-классы (Plain Old Java Object) — просто контейнеры для данных.


Используется Lombok (@Data, @Builder, @AllArgsConstructor и т.д.) — он автоматически генерирует:

getters / setters
конструкторы
toString(), equals() и т.д.

@JsonNaming(SnakeCaseStrategy.class) — превращает userName → user_name в JSON.
Аналогия: это как формы или карточки.
LoginInfo — то, что присылает пользователь при логине.
UserInfo — то, что сервер возвращает обратно.
                                                  */


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class LoginInfo {
     private String userName;
     private String password;


}
