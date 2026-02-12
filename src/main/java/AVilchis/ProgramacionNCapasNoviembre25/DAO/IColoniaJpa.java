package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;

public interface IColoniaJpa {
     Result GetByMunicipio(int idMunicipio);
}
