package Ejemplo02Facade;

public class Ejemplo02Facade {
    public static void main(String[] args) {
        SistemaDeGestion sitstema = new SistemaDeGestion();
        sitstema.registrarVenta("Laptop", 3500.00f, 1, "Juan Perez");
    }
}
