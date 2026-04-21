package stefanonitti.demo.services;

import org.springframework.stereotype.Service;
import stefanonitti.demo.entities.Dipendente;
import stefanonitti.demo.payloads.DipendenteDTO;
import stefanonitti.demo.payloads.LoginDTO;
import stefanonitti.demo.security.TokenTools;

@Service
public class AuthService {
    private final DipendenteService dipendenteService;
    private final TokenTools tokenTools;

    public AuthService(DipendenteService dipendenteService, TokenTools tokenTools){
        this.dipendenteService = dipendenteService;
        this.tokenTools = tokenTools;
    }

    public String checkCredentialsAndGenerateToken(LoginDTO body){
        Dipendente found = dipendenteService.findByEmail(body.email());
        if(found.getPassword().equals(body.password())) return this.tokenTools.generateToken(found);
        else throw new RuntimeException("Credenziali errate!");
    }
}
