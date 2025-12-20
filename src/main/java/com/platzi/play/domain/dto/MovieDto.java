package com.platzi.play.domain.dto;

import com.platzi.play.domain.Genre;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDto(
        Long id,

        @NotBlank(message = "El titulo es obligatorio")
        String title,

        @Min(value = 1,message = "La duracion debe tener minutos")
        Integer duration,

        @NotNull(message = "El genero no puede ser nulo")
        Genre genre,

        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la fecha actual")
        LocalDate releaseDate,

        @Min(value = 0,message = "El rating no puede ser menor que 0")
        @Max(value = 5,message = "El rating no puede ser mayor que 5")
        Double rating,

        Boolean state
) {
}
