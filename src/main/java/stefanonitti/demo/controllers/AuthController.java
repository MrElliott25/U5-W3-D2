package stefanonitti.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import stefanonitti.demo.entities.Dipendente;
import stefanonitti.demo.exceptions.ValidationException;
import stefanonitti.demo.payloads.DipendenteDTO;
import stefanonitti.demo.payloads.LoginDTO;
import stefanonitti.demo.services.AuthService;
import stefanonitti.demo.services.DipendenteService;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final DipendenteService dipendenteService;

    public AuthController(AuthService authService, DipendenteService dipendenteService){
        this.authService = authService;
        this.dipendenteService = dipendenteService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO body) {
        return this.authService.checkCredentialsAndGenerateToken(body);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente save(@RequestBody @Validated DipendenteDTO body, BindingResult validationResult) {

        if (validationResult.hasErrors()) {
            List<String> errors = validationResult.getFieldErrors().stream().map(error -> error.getDefaultMessage()).toList();
            throw new ValidationException(errors);
        }
        Dipendente d = new Dipendente();
        d.setUsername(body.username());
        d.setNome(body.nome());
        d.setCognome(body.cognome());
        d.setEmail(body.email());
        d.setPassword(body.password());
        return dipendenteService.save(d);
    }
}
