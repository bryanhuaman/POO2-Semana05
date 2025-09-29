package Ejemplo02Facade;

public class Marketing {
    public void promocionarProducto(String producto, float monto) {
        System.out.println("Marketing: Se promociona el producto: " + producto + " con un precio de S/." + monto);
    }
}
