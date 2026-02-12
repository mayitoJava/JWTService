package AVilchis.ProgramacionNCapasNoviembre25.Configuration;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
  //Configuracion para que el mapeo sea correcto entre las entidades JPA y las clases DTO
    @Bean
 public ModelMapper modelMapper(){
     ModelMapper modelMapper = new ModelMapper();
     
     modelMapper.getConfiguration().
             setMatchingStrategy(MatchingStrategies.STRICT)
             .setAmbiguityIgnored(true)
             .setSkipNullEnabled(true)
             .setFieldMatchingEnabled(true)
             .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE);
     
     return modelMapper;
 }
    
}