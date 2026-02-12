package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Direccion;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;

public interface IDireccionJpa {
    public Result add(Direccion direccion, int idUsuario);
    public Result update(Direccion direccion);
    public Result delete(int idDireccion);
}
