public class CrearMovimientoRequest {
    private Long productoId;
    private Long usuarioId;
    private int cantidad;
    private TipoDeMov tipoMovimiento;

    public Long getProductoId() { return productoId; }
    public Long getUsuarioId() { return usuarioId; }
    public int getCantidad() { return cantidad; }
    public TipoDeMov getTipoMovimiento() { return tipoMovimiento; }
}
