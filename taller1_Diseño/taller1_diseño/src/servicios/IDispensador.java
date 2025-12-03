package servicios;

public interface IDispensador {
    void setNext(IDispensador next);
    void handle(int cantidad);

}

