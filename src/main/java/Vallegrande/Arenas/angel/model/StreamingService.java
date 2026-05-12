package Vallegrande.Arenas.angel.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Table(name = "streaming_service")
@Data
public class StreamingService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String email;

    @NotNull(message = "El precio es obligatorio")
    @PositiveOrZero(message = "El precio debe ser positivo o cero")
    private Double precio;

    @NotBlank(message = "El plan es obligatorio")
    private String planes;

    @NotBlank(message = "La fecha de inicio es obligatoria")
    private String fechaInicio;

    private String fechaFin;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;
}