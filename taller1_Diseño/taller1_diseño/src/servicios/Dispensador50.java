package servicios;

class Dispensador50 extends DispensadorBase {
    @Override
    public void handle(int cantidad) {
        int num = cantidad / 50000;
        int resto = cantidad % 50000;

        if (num > 0) {
            System.out.println("Dispensando " + num + " billete(s) de $50.000");
        }
        if (resto > 0 && next != null) {
            next.handle(resto);
        }
    }
}
