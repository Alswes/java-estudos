public class Exercicio1 {
    public static void main(String[] args) {
        String item = "Perfil E-6171";
        String fornecedor = "CBA";
        boolean entregue = true;
        double precoUnitario = 35.2;
        int quantidade = 3;
        double valor = precoUnitario*quantidade;
        System.out.println("item: " + item);
        System.out.println("fornecedor: " + fornecedor);
        System.out.println("Preço unitário: " + precoUnitario);
        System.out.println("quantidade: " + quantidade);
        System.out.println("entregue: " + entregue);
        System.out.printf("valor: %.2f%n", valor);
    }

}