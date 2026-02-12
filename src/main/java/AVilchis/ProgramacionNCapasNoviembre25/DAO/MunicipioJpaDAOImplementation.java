package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Municipio;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MunicipioJpaDAOImplementation implements IMunicipioJpa{
    
    @Autowired
    ModelMapper modelMapper;
    
    @Autowired
    EntityManager entityManager;
    
    @Override
    public Result GetByEstado(int IdEstado){
        Result result = new Result();
        try{
            String jpql = "SELECT mun FROM Municipio mun" + "JOIN FETCH mun.estado" + "WHERE e.IdEstado = :IdEstado";
            TypedQuery<Municipio> typedQuery = entityManager.createQuery(jpql, Municipio.class).setParameter("IdEstado", IdEstado);
            List<Municipio> municipios = typedQuery.getResultList();
            result.Object = municipios;
            if(municipios == null){
                result.StatusCode = 400;
            }else if (municipios.size() == 0){
                result.StatusCode = 204;
                result.Correct = true;
            }else{
                result.StatusCode = 200;
                result.Correct = true;
            }
        }catch (Exception ex){
            result.Correct = false;
            result.StatusCode = 500;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    
}
