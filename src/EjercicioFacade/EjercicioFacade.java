package EjercicioFacade;

public class EjercicioFacade {
    public static void main(String[] args) {
        HotelFacade facade = new HotelFacade();

        //El cliente elige el servico usará:
        facade.pedirComida();
        facade.pedirMasaje();

        facade.pedirTodo();
    }
}
