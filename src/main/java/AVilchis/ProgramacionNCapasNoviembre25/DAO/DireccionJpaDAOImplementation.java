package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Direccion;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DireccionJpaDAOImplementation implements IDireccionJpa {

    @Autowired
    private EntityManager entityManager;

    @Transactional
    @Override
    public Result update(Direccion direccion) {
        Result result = new Result();
        try {
            Direccion dir = entityManager.find(direccion.getClass(), direccion.getIdDireccion());
            direccion.usuario = new Usuario();
            direccion.usuario.setIdUsuario(dir.usuario.getIdUsuario());
            if(dir !=null){
            entityManager.merge(direccion);
            result.Correct = true;
            result.StatusCode = 200;
            }else{
                result.Correct = false;
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.StatusCode = 500;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Transactional
    @Override
    public Result delete(int idDireccion) {
        Result result = new Result();
        try {
            Direccion direccion = entityManager.find(new Direccion().getClass(), idDireccion);

            if (direccion != null) {
                entityManager.remove(direccion);
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.StatusCode = 404;
            }
            

        } catch (Exception ex) {
              result.StatusCode = 500;
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Transactional
    @Override
    public Result add(Direccion direccion, int idUsuario) {
        Result result = new Result();
        try {
            
            if(direccion != null){
                direccion.usuario = new Usuario();
                direccion.usuario.setIdUsuario(idUsuario);
                entityManager.persist(direccion);
                result.Correct = true;
                  result.Object = "Realizado";
                  result.StatusCode = 201;
                
            }else{
                result.Correct = false;
                result.StatusCode = 400;
                 result.Object = "Fracaso";
            }

        } catch (Exception ex) {
            result.StatusCode = 500;
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

}