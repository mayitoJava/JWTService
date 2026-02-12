package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.Components.JwtUtil;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class LoginRestController {
    
    private JwtUtil jwtUtil;
    
    public LoginRestController(JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil;
    }
    
    @PostMapping
    public ResponseEntity login(@RequestBody Usuario usuario){
        Result result = new Result();
        
        try{
            result.Object = jwtUtil.generateToken(usuario.getEmail());
            result.StatusCode = 201;
            result.Correct = true;
            return ResponseEntity.status(result.StatusCode).body(result);
        }catch(Exception ex){
            result.StatusCode = 400;
            result.Correct = false;
            result.ex = ex;
            result.ErrorMessage = ex.getLocalizedMessage();
            return ResponseEntity.status(result.StatusCode).body(result);
        }
        
    }
    
}
