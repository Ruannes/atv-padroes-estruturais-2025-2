package atv2;

public class RestauranteApp {
    public static void main(String[] args) {
        // 1. Criando itens individuais
        MenuComponent burger = new ItemIndividual("Cheese Burger", 25.0);
        MenuComponent batata = new ItemIndividual("Batata Frita", 12.0);
        MenuComponent refrigerante = new ItemIndividual("Coca-Cola", 8.0);
        MenuComponent sorvete = new ItemIndividual("Sundae", 15.0);

        // 2. Criando um Combo Simples (Burger + Batata) com 10% de desconto
        MenuComponent comboDuplo = new Combo("Combo Casal Feliz", 10);
        comboDuplo.add(burger);
        comboDuplo.add(burger);
        comboDuplo.add(batata);

        // 3. Criando um Combo "Mega" que inclui o combo anterior + outros itens
        MenuComponent megaCombo = new Combo("Mega Banquete Família", 15);
        megaCombo.add(comboDuplo); // Combo dentro de combo!
        megaCombo.add(refrigerante);
        megaCombo.add(sorvete);

        // 4. Exibindo o Cardápio
        System.out.println("=== CARDÁPIO DO RESTAURANTE ===");
        burger.imprimir("");
        refrigerante.imprimir("");
        System.out.println("\n--- PROMOÇÕES ---");
        comboDuplo.imprimir("");
        megaCombo.imprimir("");
    }
}
