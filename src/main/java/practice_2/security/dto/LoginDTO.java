package practice_2.security.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LoginDTO(
        @NotNull @NotBlank String login,
        @NotNull @NotBlank String password
) {
}
