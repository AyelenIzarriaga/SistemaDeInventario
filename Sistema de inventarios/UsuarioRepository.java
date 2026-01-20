import java.util.ArrayList;
import java.util.List; 
 
@Repository
public class UsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    public Usuario buscarPorId(Long id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public void guardar(Usuario usuario) {
        usuarios.add(usuario);
    }
}
