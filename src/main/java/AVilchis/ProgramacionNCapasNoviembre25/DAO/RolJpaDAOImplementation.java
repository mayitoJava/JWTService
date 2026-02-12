package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Rol;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RolJpaDAOImplementation implements IRolJpa {

    @Autowired
    EntityManager entityManager;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public Result GetAll() {
        Result result = new Result();
        try {
            TypedQuery<Rol> typedQuery = entityManager.createQuery("FROM Rol", Rol.class);
            List<Rol> roles = typedQuery.getResultList();
            result.Object = roles;
            if (roles == null) {
                result.StatusCode = 400;
            } else if (roles.size() == 0) {
                result.StatusCode = 204;
                result.Correct = true;
            } else {
                result.StatusCode = 200;
                result.Correct = true;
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
