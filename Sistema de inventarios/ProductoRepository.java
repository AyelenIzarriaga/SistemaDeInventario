import java.util.ArrayList;
import java.util.List;  
@Repository
public class ProductoRepository {

    private List<Producto> productos = new ArrayList<>();

    public List<Producto> listar() {
        return productos;
    }

    public Producto buscarPorId(Long id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public void guardar(Producto producto) {
        productos.add(producto);
    }
}
