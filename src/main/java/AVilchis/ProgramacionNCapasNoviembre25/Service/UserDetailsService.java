package AVilchis.ProgramacionNCapasNoviembre25.Service;

import AVilchis.ProgramacionNCapasNoviembre25.DAO.UsuarioJpaDAOImplementation;
import AVilchis.ProgramacionNCapasNoviembre25.JPA.Usuario;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService{

    private UsuarioJpaDAOImplementation usuarioJPA;

    public void UserDetailsService(UsuarioJpaDAOImplementation usuarioJPA) {
        this.usuarioJPA = usuarioJPA;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = (Usuario) usuarioJPA.getByEmail(username).Object;

        boolean desactivado;
        desactivado = usuario.getStatus() == 0 ? true : false;

        return User.withUsername(usuario.getEmail())
                .password(usuario.getPassword())
                .roles(usuario.Rol.getNombre())
                .disabled(desactivado)
                .build();

    }
}
