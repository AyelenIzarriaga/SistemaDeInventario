import java.time.LocalDate;

public class FechaDeVentaPasada implements Criterio {

    @Override
    public boolean cumple(Producto producto, Usuario usuario, MovimientoDeInventario movimiento) {
        return !((LocalDate) movimiento.getFechaDeSalida()).isAfter(LocalDate.now());
    }
}
