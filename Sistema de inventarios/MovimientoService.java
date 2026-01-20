import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;  

@Service
public class MovimientoService {

    private final ProductoRepository productoRepository;
    private final MovimientoRepository movimientoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicioMovimientos servicioMovimientos;

    public MovimientoService(
            ProductoRepository productoRepository,
            MovimientoRepository movimientoRepository,
            UsuarioRepository usuarioRepository,
            ServicioMovimientos servicioMovimientos
    ) {
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
        this.usuarioRepository = usuarioRepository;
        this.servicioMovimientos = servicioMovimientos;
    }

    public MovimientoDeInventario crearMovimiento(CrearMovimientoRequest request) {

        Producto producto = productoRepository.buscarPorId(request.getProductoId());
        Usuario usuario = usuarioRepository.buscarPorId(request.getUsuarioId());

        MovimientoDeInventario movimiento = servicioMovimientos.crearMovimiento(
                producto,
                usuario,
                request.getCantidad(),
                request.getTipoMovimiento()
        );

        movimientoRepository.guardar(movimiento);

        return movimiento;
    }

    public List<MovimientoDeInventario> listar() {
        return movimientoRepository.listar();
    }
}
