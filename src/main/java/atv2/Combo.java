package atv2;

import java.util.ArrayList;
import java.util.List;

public class Combo extends MenuComponent {
    private String nome;
    private double descontoPercentual; // Ex: 10 para 10%
    private List<MenuComponent> itens = new ArrayList<>();

    public Combo(String nome, double descontoPercentual) {
        this.nome = nome;
        this.descontoPercentual = descontoPercentual;
    }

    @Override
    public void add(MenuComponent menuComponent) {
        itens.add(menuComponent);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (MenuComponent item : itens) {
            total += item.getPreco();
        }
        // Aplica o desconto
        return total * (1 - (descontoPercentual / 100));
    }

    @Override
    public void imprimir(String indentacao) {
        System.out.println(indentacao + "[Combo: " + getNome() + " | Preço Final: R$ " + getPreco() + "]");
        for (MenuComponent item : itens) {
            item.imprimir(indentacao + "    ");
        }
    }
}
