package AVilchis.ProgramacionNCapasNoviembre25.DAO;

import AVilchis.ProgramacionNCapasNoviembre25.JPA.Usuario;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioJpaDAOImplementation implements IUsuarioJpa {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetAll() {
        Result result = new Result();
        try {
            TypedQuery<Usuario> queryUsuario = entityManager.createQuery("FROM Usuario", Usuario.class);
            List<Usuario> usuarios = queryUsuario.getResultList();
            result.Object = usuarios;
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 400;
        }
        return result;
    }

    @Transactional
    @Override
    public Result GetById(int IdUsuario) {
        Result result = new Result();
        try {
            Usuario usuarioid = entityManager.find(Usuario.class, IdUsuario);
            result.Object = usuarioid;
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 400;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Add(Usuario usuario) {
        Result result = new Result();
        try {
            entityManager.persist(usuario);
            result.Object = usuario;
            result.Correct = true;
            result.StatusCode = 201;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 400;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Update(Usuario usuario) {
        Result result = new Result();
        try {
            entityManager.merge(usuario);
            result.Object = usuario;
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 400;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Delete(int IdUsuario) {
        Result result = new Result();
        try {
            Usuario usuario = entityManager.find(Usuario.class, IdUsuario);
            entityManager.remove(usuario);

            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 400;
        }
        return result;
    }

    @Transactional
    @Override
    public Result softDelete(Usuario usuario) {
        Result result = new Result();
        try {
            Usuario user = entityManager.find(new Usuario().getClass(), usuario.getIdUsuario());
            user.setStatus(usuario.getStatus());

            if (user.getStatus() > 1 || user.getStatus() < 0) {
                result.Correct = false;
                result.StatusCode = 404;

            } else {
                result.Correct = true;
                result.StatusCode = 200;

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
    public Result GetAllDinamico(Usuario usuario) {
        Result result = new Result();
        try {
            //String builder trabaja sobre la misma cadena, un String normal si se modifica se crea otro con la modificacion en otro espacio de memoria
            StringBuilder query = new StringBuilder("FROM Usuario WHERE UPPER(nombre) LIKE UPPER(:nombre) AND UPPER(apellidoPaterno) LIKE UPPER(:apellidoPaterno) AND UPPER(apellidoMaterno) LIKE UPPER(:apellidoMaterno)");

            TypedQuery<Usuario> queryUsuarios = entityManager.createQuery(query.toString(), Usuario.class);
            queryUsuarios.setParameter("nombre", "%" + usuario.getNombre() + "%"); //asignar parametros de entrada
            queryUsuarios.setParameter("apellidoPaterno", "%" + usuario.getApellidoPaterno() + "%");
            queryUsuarios.setParameter("apellidoMaterno", "%" + usuario.getApellidoMaterno() + "%");
            //si tiene Rol la busqueda
            if (usuario.Rol.getIdRol() != 0) {
                query.append(" AND rol.idRol = :idRol");
            }
            if (usuario.Rol.getIdRol() != 0) {
                queryUsuarios.setParameter("idRol", usuario.Rol.getIdRol());
            }
            List<Usuario> usuarios = queryUsuarios.getResultList();
            if (usuarios.isEmpty()) {
                result.StatusCode = 204;
            } else if (usuarios == null) {
                result.StatusCode = 400;
            } else {
                result.Objects = new ArrayList<>();
                for (Usuario item : usuarios) {
                    result.Objects.add(item);
                }
                result.StatusCode = 200;
            }
        } catch (Exception ex) {
            result.StatusCode = 500;
            result.Correct = false;
            result.ex = ex;
            result.ErrorMessage = ex.getLocalizedMessage();
        }
        return result;
    }
    
     @Transactional
    @Override
    public Result getByEmail(String email) {
        Result result = new Result();
        try {

            TypedQuery<Usuario> consulta = entityManager.createQuery("SELECT u FROM Usuario u WHERE u.email=:email", Usuario.class);
            consulta.setParameter("email",email);
            result.Object = consulta.getSingleResult();
            if (result.Object != null) {
                result.StatusCode = 200;
                result.Correct = true;

            } else {
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.StatusCode = 500;
            result.Correct = false;
            result.ex = ex;
            result.ErrorMessage = ex.getCause().getMessage();
        }

        return result;
    }

}
