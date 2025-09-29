package Ejemplo02Facade;

public class SistemaDeGestion {
    //Facade
    //Los atributos de la fachada, seran objetos de las clases
    //que representan a cada uno de los subsistemas
    private Recursoshumanos recursoshumanos;
    private Inventario inventario;
    private Contabilidad contabilidad;
    private Marketing marketing;

    public SistemaDeGestion() {
        this.recursoshumanos = new Recursoshumanos();
        this.inventario = new Inventario();
        this.contabilidad = new Contabilidad();
        this.marketing = new Marketing();
    }

    public void registrarVenta(String producto, float monto, int cantidad, String empleado) {
        //Delegar las tareas a los subsistemas
        inventario.actualizarInventario(producto, cantidad);
        contabilidad.registrarTransaccion(producto, monto);
        recursoshumanos.asignarComision(empleado, monto);
        marketing.promocionarProducto(producto,monto);

    }
}
