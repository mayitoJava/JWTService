package AVilchis.ProgramacionNCapasNoviembre25.Service;

import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;

@Service
//Service contiene la lógica de negocio
public class ValidationService {
    @Autowired
    private Validator validator; //Porviene de Spring

    //Metodo para validar los campos usando binding result de Spring
    //Validacion de acuerdo a las anotaciones que tenga el DTO
    public BindingResult validateObjects(Object target){
        DataBinder dataBinder = new DataBinder(target);
        dataBinder.setValidator((org.springframework.validation.Validator) validator);
        dataBinder.validate();
        
        return dataBinder.getBindingResult();
    }
    
    
}