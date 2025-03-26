import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GenerateInfoFiles {
    
    private static final String ARCHIVO_PRODUCTOS = "productos.csv";
    private static final String ARCHIVO_VENDEDORES = "vendedores.csv";
    private static final String ARCHIVO_VENTAS = "ventas.csv";
    private static final Random ALEATORIO = new Random();

    public static void main(String[] args) {
        GenerateInfoFiles generador = new GenerateInfoFiles();
        
        final int NUM_PRODUCTOS = 100;
        final int NUM_VENDEDORES = 50;
        final int REGISTROS_VENTAS = 1000;

        generador.generarProductos(NUM_PRODUCTOS);
        generador.generarVendedores(NUM_VENDEDORES);
        generador.generarVentas(REGISTROS_VENTAS, NUM_VENDEDORES, NUM_PRODUCTOS);
        
        System.out.println("Archivos generados: productos.csv, vendedores.csv, ventas.csv");
    }

    public void generarProductos(int cantidad) {
        try (FileWriter fw = new FileWriter(ARCHIVO_PRODUCTOS)) {
            for (int i = 1; i <= cantidad; i++) {
                String id = String.format("PROD_%03d", i);
                String nombre = "Producto " + i;
                double precio = 19.99 + (999.50 - 19.99) * ALEATORIO.nextDouble();
                precio = Math.round(precio * 100.0) / 100.0;
                fw.write(String.format("%s|%s|%.2f%n", id, nombre, precio));
            }
        } catch (IOException e) {
            System.err.println("Error generando productos: " + e.getMessage());
        }
    }

    public void generarVendedores(int cantidad) {
        String[] nombres = {"Carlos", "Ana", "Luis", "Marta", "Pedro", "Sofía"};
        String[] apellidos = {"García", "López", "Martínez", "González", "Rodríguez"};
        String[] sucursales = {"Norte", "Sur", "Este", "Oeste", "Centro"};

        try (FileWriter fw = new FileWriter(ARCHIVO_VENDEDORES)) {
            for (int i = 1; i <= cantidad; i++) {
                String id = String.format("VEND_%03d", i);
                String nombreCompleto = nombres[ALEATORIO.nextInt(nombres.length)] 
                        + " " 
                        + apellidos[ALEATORIO.nextInt(apellidos.length)];
                String sucursal = sucursales[ALEATORIO.nextInt(sucursales.length)];
                fw.write(String.format("%s|%s|%s%n", id, nombreCompleto, sucursal));
            }
        } catch (IOException e) {
            System.err.println("Error generando vendedores: " + e.getMessage());
        }
    }

    public void generarVentas(int registros, int maxVendedores, int maxProductos) {
        LocalDate inicio = LocalDate.of(2024, 1, 1);
        LocalDate fin = LocalDate.of(2025, 1, 1);
        long diasTotales = ChronoUnit.DAYS.between(inicio, fin);

        List<String> productos = new ArrayList<>();
        for (int i = 1; i <= maxProductos; i++) {
            productos.add(String.format("PROD_%03d", i));
        }

        List<String> vendedores = new ArrayList<>();
        for (int i = 1; i <= maxVendedores; i++) {
            vendedores.add(String.format("VEND_%03d", i));
        }

        try (FileWriter fw = new FileWriter(ARCHIVO_VENTAS)) {
            for (int i = 0; i < registros; i++) {
                String vendedor = vendedores.get(ALEATORIO.nextInt(vendedores.size()));
                String producto = productos.get(ALEATORIO.nextInt(productos.size()));
                int cantidad = 1 + ALEATORIO.nextInt(10);
                LocalDate fecha = inicio.plusDays(ALEATORIO.nextInt((int) diasTotales));
                fw.write(String.format("%s|%s|%d|%s%n", vendedor, producto, cantidad, fecha));
            }
        } catch (IOException e) {
            System.err.println("Error generando ventas: " + e.getMessage());
        }
    }
}