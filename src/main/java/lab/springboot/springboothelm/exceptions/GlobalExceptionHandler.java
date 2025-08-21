package lab.springboot.springboothelm.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.Map;
import java.util.UUID;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleException(NoHandlerFoundException e) {
        return ResponseEntity.internalServerError()
                .body(Map.of("message", e.getMessage(),
                        "timestamp", System.currentTimeMillis(),
                        "traceId", UUID.randomUUID().toString(),
                        "path", e.getRequestURL()
                ));
    }
}
