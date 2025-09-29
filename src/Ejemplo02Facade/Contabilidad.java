package Ejemplo02Facade;

public class Contabilidad {
    public void registrarTransaccion(String producto, float monto) {
        System.out.println("Contabilidad: Registrando transacción de " + producto + " monto: S/." + monto );
    }
}
