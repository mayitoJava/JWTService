package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.DireccionJpaDAOImplementation;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Direccion;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/direccion")
public class DireccionRestController {

    @Autowired
    DireccionJpaDAOImplementation direccionJpaDAOImplementation;

    @Operation(summary = "DireccionAdd", description = "Agrega una direccion")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Direccion Añadida"),
        @ApiResponse(responseCode = "400", description = "Direccion No Agregada"),
        @ApiResponse(responseCode = "500", description = "Error desconocido en el servidor")
    })
    @PostMapping("agregar/{IdUsuario}")
    public ResponseEntity direccionAdd(@PathVariable("IdUsuario") int IdUsuario, @RequestBody Direccion direccionBody) {
        Result result = direccionJpaDAOImplementation.add(direccionBody, IdUsuario);
        return ResponseEntity.status(result.StatusCode).build();
    }

    @Operation(summary = "DireccionUpdate", description = "Actualiza una direccion")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Direccion Actualizada"),
        @ApiResponse(responseCode = "404", description = "Direccion No Actualizada"),
        @ApiResponse(responseCode = "500", description = "Error desconocido en el servidor")
    })
    @PutMapping("{IdDireccion}")
    public ResponseEntity direccionUpdate(@Valid @RequestBody Direccion direccionBody, @PathVariable("IdDireccion") int IdDireccion, BindingResult bindingResult) {
        Result result = new Result();
        if (bindingResult.hasErrors()) {
            result.Correct = false;
            result.StatusCode = 202;
            bindingResult.getFieldError();
            result.Object = "Tienes errores";
        } else {
            result = direccionJpaDAOImplementation.update(direccionBody);
        }
        return ResponseEntity.status(result.StatusCode).body(result);
    }

    @Operation(summary = "DireccionDelete", description = "Borra una dirección del usuario")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario borrado"),
        @ApiResponse(responseCode = "404", description = "El usuario que se quiere borrar no existe"),
        @ApiResponse(responseCode = "500", description = "Error desconocido en el servidor")
    })
    @DeleteMapping("{IdDireccion}")
    public ResponseEntity direccionDelete(@PathVariable("IdDireccion") int idDireccion) {
        Result result = direccionJpaDAOImplementation.delete(idDireccion);
        return ResponseEntity.status(result.StatusCode).body(result);
    }

}
