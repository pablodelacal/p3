
package edu.comillas.icai.gitt.pat.spring.p3.errores;

import java.time.OffsetDateTime;
import java.util.List;

public record ModeloError(
        int status,           // Codigo HTTP (400, 404, 500...)
        String message,       // Mensaje del error
        String path,          // Ruta
        OffsetDateTime time,  // Fecha/hora del error
        List<FieldError> errorescampo) // Lista de fallos por si falla el @Valid
{
    // Record interno para los fallos en campos especificos (ej. nombre vacio)
    public record FieldError (String field, String message) {}

}