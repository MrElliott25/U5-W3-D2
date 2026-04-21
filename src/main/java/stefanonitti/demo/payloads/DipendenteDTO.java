package stefanonitti.demo.payloads;

import jakarta.validation.constraints.*;

public record DipendenteDTO(
        @NotBlank(message = "Username obbligatorio!")
        @Size(min = 3, max = 20, message = "Lo username deve essere tra 3 e 20 caratteri")
        String username,

        @NotBlank(message = "Inseriscimi un nome!")
        String nome,

        @NotBlank(message = "Non dirmi che non hai un cognome..")
        String cognome,

        @Email(message = "Inserire un indirizzo email valido!")
        @NotBlank(message = "Senza mail come ti avviso del viaggio?")
        String email,

        @NotBlank(message = "La password è obbligatoria!")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*])[a-zA-Z0-9!@#$%^&*]{8,20}$", message = "La password deve essere tra gli 8 e i 20 caratteri, e deve contenere una miuscola, una minuscola, un carattere speciale e un numero!")
        String password
) {}
