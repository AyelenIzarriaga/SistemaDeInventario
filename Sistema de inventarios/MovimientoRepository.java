import java.util.ArrayList;
import java.util.List;  
@Repository
public class MovimientoRepository {

    private List<MovimientoDeInventario> movimientos = new ArrayList<>();

    public void guardar(MovimientoDeInventario movimiento) {
        movimientos.add(movimiento);
    }

    public List<MovimientoDeInventario> listar() {
        return movimientos;
    }
}
