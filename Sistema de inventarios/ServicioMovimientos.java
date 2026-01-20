import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
public class ServicioMovimientos {

    private final List<Criterio> criterios;

    public ServicioMovimientos() {
        this.criterios = List.of(
                new ProductoVencido(),
                new FechaDeVentaPasada(),
                new ProductoNoExistente(),
                new StockDisp(0)
        );
    }

    public MovimientoDeInventario crearMovimiento(
            Producto producto,
            Usuario usuario,
            int cantidad,
            TipoDeMov tipoMovimiento
    ) {

        int ingreso = 0;
        int salida = 0;

        if (tipoMovimiento == TipoDeMov.INGRESO) {
            ingreso = cantidad;
        } else {
            salida = cantidad;
        }

        MovimientoDeInventario movimiento = new MovimientoDeInventario(
                ingreso,
                salida,
                LocalDate.now(),
                LocalDate.now(),
                tipoMovimiento,
                producto
        );

        for (Criterio criterio : criterios) {
            if (!criterio.cumple(producto, usuario, movimiento)) {
                throw new RuntimeException("No se puede realizar el movimiento");
            }
        }

        if (tipoMovimiento == TipoDeMov.INGRESO) {
            producto.ingresarStock(cantidad);
        } else {
            producto.retirarStock(cantidad);
        }

        return movimiento;
    }
}

