
import java.util.ArrayList;
import java.util.List;

interface Component {
    double calcularPrecio();
    String obtenerDescripcion();
}

class Producto implements Component {
    private String nombre;
    private double precioBase;
    private String categoria;
    
    public Producto(String nombre, double precioBase, String categoria) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.categoria = categoria;
    }
    
    @Override
    public double calcularPrecio() {
        return precioBase;
    }
    
    @Override
    public String obtenerDescripcion() {
        return nombre + " (" + categoria + ")";
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
}

abstract class Decorator implements Component {
    protected Component component;
    
    public Decorator(Component component) {
        this.component = component;
    }
    
    @Override
    public double calcularPrecio() {
        return component.calcularPrecio();
    }
    
    @Override
    public String obtenerDescripcion() {
        return component.obtenerDescripcion();
    }
}

class DescuentoGeneralDecorator extends Decorator {
    private double porcentajeDescuento;
    
    public DescuentoGeneralDecorator(Component component, double porcentajeDescuento) {
        super(component);
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public double calcularPrecio() {
        double precioBase = super.calcularPrecio();
        double descuento = precioBase * porcentajeDescuento;
        return precioBase - descuento;
    }
    
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " [Descuento General: " + (porcentajeDescuento * 100) + "%]";
    }
}

class DescuentoVIPDecorator extends Decorator {
    private double porcentajeDescuento;
    
    public DescuentoVIPDecorator(Component component, double porcentajeDescuento) {
        super(component);
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public double calcularPrecio() {
        double precioBase = super.calcularPrecio();
        double descuento = precioBase * porcentajeDescuento;
        return precioBase - descuento;
    }
    
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " [Descuento VIP: " + (porcentajeDescuento * 100) + "%]";
    }
}

interface Command {
    void ejecutar();
}

class AplicarDescuentoGeneralCommand implements Command {
    private Component producto;
    private double porcentajeDescuento;
    
    public AplicarDescuentoGeneralCommand(Component producto, double porcentajeDescuento) {
        this.producto = producto;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public void ejecutar() {
        Component productoConDescuento = new DescuentoGeneralDecorator(producto, porcentajeDescuento);
        System.out.println("Ejecutando comando: Aplicar Descuento General");
        System.out.println("Producto: " + productoConDescuento.obtenerDescripcion());
        System.out.println("Precio original: $" + producto.calcularPrecio());
        System.out.println("Precio con descuento: $" + productoConDescuento.calcularPrecio());
    }
}

class AplicarDescuentoVIPCommand implements Command {
    private Component producto;
    private double porcentajeDescuento;
    
    public AplicarDescuentoVIPCommand(Component producto, double porcentajeDescuento) {
        super();
        this.producto = producto;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public void ejecutar() {
        Component productoConDescuento = new DescuentoVIPDecorator(producto, porcentajeDescuento); 
        System.out.println("Ejecutando comando: Aplicar Descuento VIP");
        System.out.println("Producto: " + productoConDescuento.obtenerDescripcion());
        System.out.println("Precio original: $" + producto.calcularPrecio());
        System.out.println("Precio con descuento VIP: $" + productoConDescuento.calcularPrecio());
    }
}

class Invoker {
    private List<Command> comandos;
    
    public Invoker() {
        this.comandos = new ArrayList<>();
    }
    
    public void agregarComando(Command comando) {
        comandos.add(comando);
    }
    
    public void ejecutarComandos() {
        for (Command comando : comandos) {
            comando.ejecutar();
        }
    }
}


class SistemaDescuentos {
    
    public static void main(String[] args) {
        System.out.println("        SISTEMA DE DESCUENTOS  ");
        System.out.println("=======================================");
        
        Producto camisa = new Producto("Camisa Casual", 50000, "Ropa");
        Producto pantalon = new Producto("Pantalón Deportivo", 80000, "Ropa"); 
        Producto zapatos = new Producto("Zapatos Formales", 120000, "Calzado");
        
        System.out.println("\n=== PATRÓN DECORATOR ===");
        
        Component camisaConDescuento = new DescuentoGeneralDecorator(camisa, 0.10); 
        System.out.println("Producto: " + camisaConDescuento.obtenerDescripcion());
        System.out.println("Precio original: $" + camisa.calcularPrecio());
        System.out.println("Precio con descuento: $" + camisaConDescuento.calcularPrecio());
        
        System.out.println("\n=== PATRÓN COMMAND ===");
        
        
        Command comando1 = new AplicarDescuentoGeneralCommand(pantalon, 0.10); 
        Command comando2 = new AplicarDescuentoVIPCommand(zapatos, 0.20); 
        
        
        Invoker invoker = new Invoker();
        invoker.agregarComando(comando1);
        invoker.agregarComando(comando2);
        
        invoker.ejecutarComandos();
        
        System.out.println("\n======================================================");
        
    }
}