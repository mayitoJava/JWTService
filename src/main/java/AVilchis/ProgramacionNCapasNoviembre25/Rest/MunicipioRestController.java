package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.MunicipioJpaDAOImplementation;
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
@RequestMapping("api/municipio")
public class MunicipioRestController {

    @Autowired
    MunicipioJpaDAOImplementation municipioJpaDAOImplementation;

    @Operation(summary = "getByEstado", description = "Obtiene los Municipios por Estado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "500", description = "Error desconocido al obtener los Municipios"),
        @ApiResponse(responseCode = "400", description = "Error en la petición, solicitud incorrecta"),
        @ApiResponse(responseCode = "204", description = "Exito al resolver la solicitud pero no hay Municipios guardados"),
        @ApiResponse(responseCode = "200", description = "Exito al resolver la solicitud y trae los Municipios del Estado")
    })
    @GetMapping("estado/{idEstado}")
    public ResponseEntity getByIdEstado(@PathVariable("idEstado") int idEstado) {
        Result result = municipioJpaDAOImplementation.GetByEstado(idEstado);

        return ResponseEntity.status(result.StatusCode).body(result);

    }

}