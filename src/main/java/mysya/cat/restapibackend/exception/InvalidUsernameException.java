package mysya.cat.restapibackend.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/* Если пользователь не "Tanya" — сервер бросает это исключение и возвращает статус 401 Unauthorized.
@ResponseStatus — говорит Spring, какой HTTP-статус возвращать.                               */



@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
public class InvalidUsernameException extends Error {


}
