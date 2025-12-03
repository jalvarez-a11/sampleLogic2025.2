package servicios;

abstract class DispensadorBase implements IDispensador {

protected IDispensador next;

    @Override
    public void setNext(IDispensador next) {
        this.next = next;
    }

    @Override
    public abstract void handle(int cantidad);
}
