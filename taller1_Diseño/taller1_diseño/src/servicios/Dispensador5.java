package servicios;

class Dispensador5 extends DispensadorBase {
    @Override
    public void handle(int cantidad) {
        if (cantidad % 5000 != 0) {
            System.out.println("Error: La cantidad debe ser múltiplo de 5.000");
            return;
        }

        int num = cantidad / 5000;
        if (num > 0) {
            System.out.println("Dispensando " + num + " billete(s) de $5.000");
        }
    }
}
