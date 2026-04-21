package stefanonitti.demo.payloads;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
        @NotBlank(message = "Email obbligatoria!")
        String email,

        @NotBlank(message = "Password obbligatoria!")
        String password
) {
}
