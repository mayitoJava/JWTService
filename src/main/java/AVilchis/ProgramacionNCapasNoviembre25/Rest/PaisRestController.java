package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.PaisJpaDAOImplementation;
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
@RequestMapping("api/pais")
public class PaisRestController {

    @Autowired
    PaisJpaDAOImplementation paisJpaDAOImplementation;

    @Operation(summary = "paisGetAll", description = "Obtiene todos los paises")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "500", description = "Error desconocido al obtener los paises"),
        @ApiResponse(responseCode = "400", description = "Error en la petición, solicitud incorrecta"),
        @ApiResponse(responseCode = "204", description = "Exito al resolver la solicitud pero no hay paises"),
        @ApiResponse(responseCode = "200", description = "Exito al resolver la solicitud y trae paises")
    })
    @GetMapping
    public ResponseEntity paisGetAll() {
        Result result = paisJpaDAOImplementation.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}