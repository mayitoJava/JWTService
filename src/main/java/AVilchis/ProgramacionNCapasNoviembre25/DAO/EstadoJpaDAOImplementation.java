package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Estado;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EstadoJpaDAOImplementation implements IEstadoJpa {
    
    
//    @Autowired
//    ModelMapper modelMapper;
    
    @Autowired
    EntityManager entityManager;

    @Override
    public Result GetByPais(int idPais) {
        Result result = new Result();
        try{
            String jpql = "SELECT e FROM Estado e"
                    + " JOIN FETCH e.pais p "
                    + "WHERE p.idPais = :idPais";
            TypedQuery<Estado> typedQuery = entityManager.createQuery(jpql,Estado.class).setParameter("idPais", idPais);
            List<Estado> estados = typedQuery.getResultList();//Obteniendo el resultado de la consulta     
            result.Object = estados;    
             if(estados == null){
                 result.StatusCode = 400;
            }else if(estados.size() == 0){
                 result.StatusCode = 204;
                  result.Correct = true;
            }else{
                result.StatusCode = 200;
                 result.Correct = true;           
            }       
        }catch(Exception ex){
            result.StatusCode = 500;
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }       
        return result; 
    }
    
}