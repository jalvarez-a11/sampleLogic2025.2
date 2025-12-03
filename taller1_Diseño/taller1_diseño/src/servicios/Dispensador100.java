package servicios;

class Dispensador100 extends DispensadorBase {
    @Override
    public void handle(int cantidad) {
        int num = cantidad / 100000;
        int resto = cantidad % 100000;

        if (num > 0) {
            System.out.println("Dispensando " + num + " billete(s) de $100.000");
        }
        if (resto > 0 && next != null) {
            next.handle(resto);
        }
    }
}
