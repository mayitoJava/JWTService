package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;

public interface IEstadoJpa {
    Result GetByPais(int idPais);
}
