import java.time.LocalDate;

public class MovimientoDeInventario {

    private int ingresoDeStock;
    private int salidaDeStock;
    private LocalDate fechaDeIngreso;
    private LocalDate fechaDeSalida;
    private TipoDeMov tipoMovimiento;
    private Producto producto;

    public MovimientoDeInventario(int ingresoDeStock, int salidaDeStock,
                                  LocalDate fechaDeIngreso, LocalDate fechaDeSalida,
                                  TipoDeMov tipoMovimiento, Producto producto) {
        this.ingresoDeStock = ingresoDeStock;
        this.salidaDeStock = salidaDeStock;
        this.fechaDeIngreso = fechaDeIngreso;
        this.fechaDeSalida = fechaDeSalida;
        this.tipoMovimiento = tipoMovimiento;
        this.producto = producto;
    }

    public Producto getProducto() {
        return producto;
    }

    public TipoDeMov getTipoMovimiento() {
        return tipoMovimiento;
    }

    public int getIngresoDeStock() {
        return ingresoDeStock;
    }

    public int getSalidaDeStock() {
        return salidaDeStock;
    }

    Object getFechaDeSalida() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
