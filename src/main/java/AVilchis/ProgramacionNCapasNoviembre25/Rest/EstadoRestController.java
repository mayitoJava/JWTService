package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.EstadoJpaDAOImplementation;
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
@RequestMapping("api/estado")
public class EstadoRestController {

    @Autowired
    EstadoJpaDAOImplementation estadoJpaDAOImplementation;

    @Operation(summary = "getByPais", description = "Obtiene el Estado por Pais")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "500", description = "Error desconocido al obtener los Estados"),
        @ApiResponse(responseCode = "400", description = "Error en la petición, solicitud incorrecta"),
        @ApiResponse(responseCode = "204", description = "Exito al resolver la solicitud pero no hay Estados"),
        @ApiResponse(responseCode = "200", description = "Exito al resolver la solicitud y trae los Estados del Pais")
    })
    @GetMapping("pais/{idPais}")
    public ResponseEntity getByPais(@PathVariable("idPais") int idPais) {
        Result result = estadoJpaDAOImplementation.GetByPais(idPais);
        return ResponseEntity.status(result.StatusCode).body(result);
    }

}
