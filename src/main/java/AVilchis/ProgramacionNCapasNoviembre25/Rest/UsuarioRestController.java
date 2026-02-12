package AVilchis.ProgramacionNCapasNoviembre25.Rest;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.UsuarioJpaDAOImplementation;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Usuario;
import AVilchis.ProgramacionNCapasNoviembre25.Service.ValidationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/usuarios")
public class UsuarioRestController {

    @Autowired
    UsuarioJpaDAOImplementation usuarioJpaDAOImplementation;

    @Autowired
    private ValidationService ValidationService;

    @Operation(summary = "GetAll", description = "Obtiene todos los usuarios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "500", description = "Ha sucedio un error desconocido que puede tener que ver con la petición"),
        @ApiResponse(responseCode = "400", description = "Peticion incorrecta, por lo que no se encontraron usuarios"),
        @ApiResponse(responseCode = "204", description = "Peticion correcta, pero no se encontraron usuarios"),
        @ApiResponse(responseCode = "200", description = "Todo correcto")
    })
    @GetMapping
    public ResponseEntity getAll() {
        Result result = usuarioJpaDAOImplementation.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }

    @Operation(summary = "GetById", description = "Obtiene el user por su Id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Correcto al cargar"),
        @ApiResponse(responseCode = "400", description = "Algo marco error en la peticion"),
        @ApiResponse(responseCode = "404", description = "Usuario inexistente")
    })
    @GetMapping("usuario/{IdUsuario}")
    public ResponseEntity getById(@PathVariable("IdUsuario") int IdUsuario) {
        Result result = usuarioJpaDAOImplementation.GetById(IdUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @Operation(summary = "AddUser", description = "Agregar a un nuevo usuario")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuario nuevo cargado"),
        @ApiResponse(responseCode = "400", description = "Ocurrio un error al cargar el usuario"),
        @ApiResponse(responseCode = "500", description = "Hay un error en el servidor")
    })
    @PostMapping
    public ResponseEntity addUsuario(@RequestBody Usuario body){
        Result result = usuarioJpaDAOImplementation.Add(body);
        return ResponseEntity.status(result.StatusCode).body(result.Correct);
    }
    
    @Operation(summary = "UpdateUser", description = "Actualizar usuario existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario Actualizado"),
        @ApiResponse(responseCode = "400", description = "No se pudo actualizar, falto un dato oh los datos estan incorrectos"),
        @ApiResponse(responseCode = "500", description = "Error desconocido")
    })
    @PutMapping("{IdUsuario}")
    public ResponseEntity updateUsuario(@RequestBody Usuario usuarioBody){
        Result result = new Result();
        result = usuarioJpaDAOImplementation.Update(usuarioBody);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @Operation(summary = "DeleteUsuario", description = "Eliminar usuario existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario eliminado"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado asi que no se puede eliminar"),
        @ApiResponse(responseCode = "500", description = "Algo fallo en el servidor")
    })
    @DeleteMapping("{IdUsuario}")
    public ResponseEntity deleteUsuario(@PathVariable("IdUsuario") int IdUsuario){
        Result result = usuarioJpaDAOImplementation.Delete(IdUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @Operation(summary = "BusquedaDinamica", description = "Busca el usuario por nombre, apellidos o rol")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
        @ApiResponse(responseCode = "204", description = "La busqueda se realizo pero no hay ningun usuario con esos datos"),
        @ApiResponse(responseCode = "404", description = "Algun dato se puso erroneo asi que no se puede buscar"),
        @ApiResponse(responseCode = "500", description = "Error en el servidor")
    })
    @PostMapping("/busqueda")
    public ResponseEntity busquedaAbierta(@RequestBody Usuario usuarioBody){
        Result result = usuarioJpaDAOImplementation.GetAllDinamico(usuarioBody);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @Operation(summary = "bajaLogica", description = "Desactivacion de usuarios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario desactivado"),
        @ApiResponse(responseCode = "404", description = "Status invalido o incorrecto"),
        @ApiResponse(responseCode = "500", description = "Error en el servidor")
    })
    @PatchMapping("/{IdUsuario}/{status}")
    public ResponseEntity bajaLogica(@PathVariable("IdUsuario") int IdUsuario, @PathVariable("status") int status){
        Usuario usuarioBody = new Usuario();
        usuarioBody.setIdUsuario(IdUsuario);
        usuarioBody.setStatus(status);
        Result result = usuarioJpaDAOImplementation.softDelete(usuarioBody);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
}
