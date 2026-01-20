import java.time.LocalDate;
 
public class ProductoVencido implements Criterio {

    @Override
    public boolean cumple(Producto producto, Usuario usuario, MovimientoDeInventario movimiento) {
        if (producto.getFechaVencimiento() == null) return true;

        return ( (LocalDate) producto.getFechaVencimiento()).isAfter(LocalDate.now());
    }
}
