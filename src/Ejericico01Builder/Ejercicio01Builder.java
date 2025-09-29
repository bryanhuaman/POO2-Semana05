package Ejericico01Builder;

public class Ejercicio01Builder {
    public static void main(String[] args) {
        Computadora basica = new ComputadoraBuilder()
                .setMarca("Lenovo")
                .setModelo("Ideapad 3")
                .build();
        basica.mostrarDatos();

        Computadora oficina = new ComputadoraBuilder()
                .setMarca("Hp")
                .setModelo("15-dw3004la")
                .setProcesador("Intel Core i5")
                .setSistemaOperativo("Windows 11")
                .setAlmacenamiento(1024)
                .build();
        oficina.mostrarDatos();
    }
}
