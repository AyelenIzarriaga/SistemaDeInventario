import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    public MovimientoDeInventario crear(@RequestBody CrearMovimientoRequest request) {
        return movimientoService.crearMovimiento(request);
    }

    @GetMapping
    public List<MovimientoDeInventario> listar() {
        return movimientoService.listar();
    }
}
