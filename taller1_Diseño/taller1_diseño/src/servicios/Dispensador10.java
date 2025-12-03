package servicios;

class Dispensador10 extends DispensadorBase {
    @Override
    public void handle(int cantidad) {
        int num = cantidad / 10000;
        int resto = cantidad % 10000;

        if (num > 0) {
            System.out.println("Dispensando " + num + " billete(s) de $10.000");
        }
        if (resto > 0 && next != null) {
            next.handle(resto);
        }
    }
}
