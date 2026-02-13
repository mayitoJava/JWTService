package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.ColoniaJpaDAOImplementation;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/colonia")
public class ColoniaRestController {
    
    @Autowired
    ColoniaJpaDAOImplementation coloniaJpaDAOImplementation;
    
    @Operation(summary = "GetByMunicipio", description = "Obtiene la Colonia por Municipio")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "500", description = "Error desconocido al obtener la colonia"),
        @ApiResponse(responseCode = "400", description = "Error en la peticion, solicitud incorrecta"),
        @ApiResponse(responseCode = "204", description = "Exito pero no hay colonia"),
        @ApiResponse(responseCode = "200", description = "Exito se encontro la colonia")
    })
    @GetMapping("municipio/{IdMunicipio}")
    public ResponseEntity GetByMunicipio(@PathVariable("IdMunicipio") int IdMunicipio){
        Result result = coloniaJpaDAOImplementation.GetByMunicipio(IdMunicipio);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
}
