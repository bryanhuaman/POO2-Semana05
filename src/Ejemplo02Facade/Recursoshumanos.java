package Ejemplo02Facade;

public class Recursoshumanos {
    public void asignarComision(String empleado, float monto) {
        float comision = monto * 0.10f; // 10% de comisión
        System.out.println("Recursos Humanos: Asignando comisión de S/." + comision + " al empleado: " + empleado);
    }
}
