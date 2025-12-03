package servicios;

public class Cajero {
    public static void main(String[] args) {
        // Crear la cadena de responsabilidad
        IDispensador d100 = new Dispensador100();
        IDispensador d50 = new Dispensador50();
        IDispensador d20 = new Dispensador20();
        IDispensador d10 = new Dispensador10();
        IDispensador d5 = new Dispensador5();

        d100.setNext(d50);
        d50.setNext(d20);
        d20.setNext(d10);
        d10.setNext(d5);

        // Cantidad solicitada
        int cantidad = 385000;
        System.out.println("Solicitando $" + cantidad + "...");
        d100.handle(cantidad);
    }
}
