public class StockDisp implements Criterio {

    public StockDisp(int par) {
    }

    @Override
    public boolean cumple(Producto producto, Usuario usuario, MovimientoDeInventario movimiento) {

        if (movimiento.getTipoMovimiento() == TipoDeMov.INGRESO) {
            return true;
        }

        int stockActual = producto.getStock();
        int salida = movimiento.getSalidaDeStock();

        return stockActual >= salida;
    }
}
