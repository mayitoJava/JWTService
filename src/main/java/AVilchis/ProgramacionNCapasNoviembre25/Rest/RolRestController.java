package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.RolJpaDAOImplementation;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/rol")
public class RolRestController {
    @Autowired
    RolJpaDAOImplementation rolJpaDAOImplementation;
    
    @Operation(summary = "getAll", description="Obtiene todos los roles")
    @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description="Peticion correcta, si hay roles"),
           @ApiResponse(responseCode = "204", description="Peticion correcta, pero no hay roles en la base de datos"),
           @ApiResponse(responseCode = "400", description="Error en la peticion"),
           @ApiResponse(responseCode = "500", description="Error desconocido")
        
    })
    @GetMapping
    public ResponseEntity getAll(){
        Result result = rolJpaDAOImplementation.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    
}