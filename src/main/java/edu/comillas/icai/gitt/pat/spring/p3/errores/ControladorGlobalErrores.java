package edu.comillas.icai.gitt.pat.spring.p3.errores;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.List;

// Uso @RestControllerAdvice pq es un manejador global que afecta a toda la aplicación
@RestControllerAdvice
public class ControladorGlobalErrores {

    // Para errores que lanzamos a mano con throw new ResponseStatusException (ej. 404 o 409)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ModeloError> ControladorResponseStatusException(ResponseStatusException ex, HttpServletRequest request) {
        // Pillamos el código de la excepción para que la respuesta sea coherente
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());

        // Montamos el body con nuestro record para que el JSON sea siempre igual
        ModeloError bodyerror = new ModeloError (
                status.value(),
                ex.getReason(), // El msj explicativo que hayamos puesto en el service
                request.getRequestURI(), // El path donde ha petao
                OffsetDateTime.now(),
                null);
        return ResponseEntity.status(status).body(bodyerror);
    }

    // Salta cuando falla el @Valid del @RequestBody (validación de campos del JSON)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ModeloError> ControladorMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST; // Si los datos están mal mando un 400

        // Usamos streams para sacar la lista de campos que no cumplen
        List<ModeloError.FieldError> listaerror = ex.getBindingResult()
                .getFieldErrors() // Pillamos solo fallos de campos específicos
                .stream()
                .map(err -> new ModeloError.FieldError(err.getField(),err.getDefaultMessage()))
                .toList();

        // En el body metemos la lista de errores
        ModeloError bodyerror = new ModeloError (
                status.value(),
                "Datos invalidos",
                request.getRequestURI(),
                OffsetDateTime.now(),
                listaerror
        );
        return ResponseEntity.status(status).body(bodyerror);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ModeloError> ControladorGeneralException (Exception ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR; // Algo ha fallado dentro del servidor

        ModeloError bodyerror = new ModeloError (
                status.value(),
                "Error interno del servidor",
                request.getRequestURI(),
                OffsetDateTime.now(),
                null);
        return ResponseEntity.status(status).body(bodyerror);
    }
}