public class ProductoNoExistente implements Criterio {

    @Override
    public boolean cumple(Producto producto, Usuario usuario, MovimientoDeInventario movimiento) {
        return producto != null;
    }
}
