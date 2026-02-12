package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Pais;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PaisJpaDAOImplementation implements IPaisJpa{
    
    @Autowired
    ModelMapper modelMapper;
    
    @Autowired
    EntityManager entityManager;
    
    @Override
    public Result GetAll(){
        Result result = new Result();
        try{
            TypedQuery<Pais> typedQuery = entityManager.createQuery("FROM Pais", Pais.class);
            List<Pais> paises = typedQuery.getResultList();
            result.Object = paises;
             if(paises == null){
                 result.StatusCode = 400;
            }else if(paises.size() == 0){
                 result.StatusCode = 204;
                  result.Correct = true;
            }else{
                result.StatusCode = 200;
                 result.Correct = true;
            }
        }catch (Exception ex){
            result.StatusCode = 500;
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    
}
