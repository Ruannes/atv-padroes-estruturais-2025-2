package atv2;

public abstract class MenuComponent {
    public void add(MenuComponent menuComponent) {
        throw new UnsupportedOperationException();
    }

    public abstract String getNome();
    public abstract double getPreco();

    public void imprimir(String indentacao) {
        throw new UnsupportedOperationException();
    }
}
