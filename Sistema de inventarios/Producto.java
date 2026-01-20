import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;  

public class Producto {

    private Long id;
    private String nombre;
    private String marca;
    private List<String> proveedores = new ArrayList<>();
    private int stock;
    private CategoriaProd categoria;
    private LocalDate fechaDeVencimiento;

    public Producto(Long id, String nombre, String marca, int stock,
                    CategoriaProd categoria, LocalDate fechaDeVencimiento) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.stock = stock;
        this.categoria = categoria;
        this.fechaDeVencimiento = fechaDeVencimiento;
    }

    public Long getId() { return id; }

    public String getNombre() { return nombre; }

    public int getStock() { return stock; }

    public LocalDate getVencimiento() { return fechaDeVencimiento; }

    public void ingresarStock(int cantidad) {
        this.stock += cantidad;
    }

    public void retirarStock(int cantidad) {
        if (cantidad > stock) {
            throw new RuntimeException("Stock insuficiente");
        }
        this.stock -= cantidad;
    }

    Object getFechaVencimiento() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}