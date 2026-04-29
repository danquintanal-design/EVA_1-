package cl.app.taskflow.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Task {

    private Long id;
    @NotBlank(message = "La descripción de la tarea es obligatoria")
    private String descripcion;
    @NotBlank(message = "El estado es obligatorio (ej. PENDIENTE, EN_PROGRESO, COMPLETADA)")
    private String estado;
    @NotBlank(message = "La prioridad es obligatoria (ej. ALTA, MEDIA, BAJA)")
    private String prioridad;
    @NotBlank(message = "El responsable es obligatorio")
    private String responsable;
    private LocalDate fechaCreacion;
}
