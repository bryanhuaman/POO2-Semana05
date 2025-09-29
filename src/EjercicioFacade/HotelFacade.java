package EjercicioFacade;

public class HotelFacade {
    //Recepcion del hotel
    private Cocina cocina;
    private Spa spa;
    private Lavanderia lavanderia;

    //Creamos instacia de cada una de las clases
    public HotelFacade() {
        this.cocina = new Cocina();
        this.spa = new Spa();
        this.lavanderia = new Lavanderia();
    }

    public void pedirComida() {
        cocina.prepararComida();
    }

    public void pedirMasaje() {
        spa.reservarMasaje();
    }

    public void pedirLavanderia() {
        lavanderia.lavarRopa();
    }

    public void pedirTodo() {
        cocina.prepararComida();
        spa.reservarMasaje();
        lavanderia.lavarRopa();
    }




}
