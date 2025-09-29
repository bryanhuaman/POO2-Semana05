package Ejericico01Builder;

public class Computadora {
    private String marca;
    private String modelo;
    private String procesador;
    private String tarjetaGrafica;
    private int memoriaRAM;
    private int almacenamiento;
    private String tipoAlmacenamiento;
    private boolean tieneBluetooth;
    private boolean tieneWiFi;
    private boolean tieneWebcam;
    private String sistemaOperativo;

    //Constructor privado, solo puede ser invocado desde la clase ComputadoraBuilder
    //Ello fuerza a que todos los objetos se contruyan de manera controlada
    private Computadora(ComputadoraBuilder builder) {
        this.marca = builder.getMarca();
        this.modelo = builder.getModelo();
        this.procesador = builder.getProcesador();
        this.tarjetaGrafica = builder.getTarjetaGrafica();
        this.memoriaRAM = builder.getMemoriaRAM();
        this.almacenamiento = builder.getAlmacenamiento();
        this.tipoAlmacenamiento = builder.getTipoAlmacenamiento();
        this.tieneBluetooth = builder.isTieneBluetooth();
        this.tieneWiFi = builder.isTieneWiFi();
        this.tieneWebcam = builder.isTieneWebcam();
        this.sistemaOperativo = builder.getSistemaOperativo();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getTarjetaGrafica() {
        return tarjetaGrafica;
    }

    public void setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getTipoAlmacenamiento() {
        return tipoAlmacenamiento;
    }

    public void setTipoAlmacenamiento(String tipoAlmacenamiento) {
        this.tipoAlmacenamiento = tipoAlmacenamiento;
    }

    public boolean isTieneBluetooth() {
        return tieneBluetooth;
    }

    public void setTieneBluetooth(boolean tieneBluetooth) {
        this.tieneBluetooth = tieneBluetooth;
    }

    public boolean isTieneWiFi() {
        return tieneWiFi;
    }

    public void setTieneWiFi(boolean tieneWiFi) {
        this.tieneWiFi = tieneWiFi;
    }

    public boolean isTieneWebcam() {
        return tieneWebcam;
    }

    public void setTieneWebcam(boolean tieneWebcam) {
        this.tieneWebcam = tieneWebcam;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public void mostrarDatos() {
        if(marca !=null) System.out.println("Marca: " + marca);
        if(modelo !=null) System.out.println("Modelo: " + modelo);
        if(procesador !=null) System.out.println("Procesador: " + procesador);
        if(tarjetaGrafica !=null) System.out.println("Tarjeta Gráfica: " + tarjetaGrafica);
        if(memoriaRAM !=0) System.out.println("Memoria RAM: " + memoriaRAM);
        if(almacenamiento !=0) System.out.println("Almacenamiento: " + almacenamiento);
        if(tipoAlmacenamiento !=null) System.out.println("Tipo de Almacenamiento: " + tipoAlmacenamiento);
        if(tieneBluetooth) System.out.println("Tiene Bluetooth: Sí");
        if(tieneWiFi) System.out.println("Tiene WiFi: Sí");
        if(tieneWebcam) System.out.println("Tiene Webcam: Sí");
        if(sistemaOperativo !=null) System.out.println("Sistema Operativo: " + sistemaOperativo);
    }

    //Método estático para crear un objeto de la clase computadora desde ComputadoraBuilder
    public static Computadora crearComputadora(ComputadoraBuilder builder) { //Static crea una unica instancia
        return new Computadora(builder);
    }
}
