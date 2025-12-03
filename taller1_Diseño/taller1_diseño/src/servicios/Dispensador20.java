package servicios;

class Dispensador20 extends DispensadorBase {
    @Override
    public void handle(int cantidad) {
        int num = cantidad / 20000;
        int resto = cantidad % 20000;

        if (num > 0) {
            System.out.println("Dispensando " + num + " billete(s) de $20.000");
        }
        if (resto > 0 && next != null) {
            next.handle(resto);
        }
    }
}