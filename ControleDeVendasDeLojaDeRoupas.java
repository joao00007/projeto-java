import java.util.Scanner;

public class ControleDeVendasDeLojaDeRoupas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double camiseta = 39.90;
        double calcaJeans = 89.90;
        double jaqueta = 149.90;
        double bone = 24.90;

        double valorTotal = 0;

        int qtdCamiseta = 0;
        int qtdCalcaJeans = 0;
        int qtdJaqueta = 0;
        int qtdBone = 0;

        System.out.println("Digite -1 para encerrar o programa");

        while(true){
            System.out.println("Qual produto você quer? [1- Camiseta, 2- Calça Jeans, 3- Jaqueta, 4- Boné]:");
            int produto = sc.nextInt();
            if(produto == -1){
                System.out.println("----------PROGRAMA ENCERRADO-----------");
                break;
            }
            System.out.println("Quantas você quer: ");
            int quantidade = sc.nextInt();

            double valorProduto;

            switch (produto){
                case 1:
                    valorProduto = camiseta;
                    qtdCamiseta += quantidade;
                    break;
                case 2:
                    valorProduto = calcaJeans;
                    qtdCalcaJeans += quantidade;
                    break;
                case 3:
                    valorProduto = jaqueta;
                    qtdJaqueta += quantidade;
                    break;
                case 4:
                    valorProduto = bone;
                    qtdBone += quantidade;
                    break;
                default:
                    System.out.println("Codigo invalido!! ");
                    continue;
            }
            valorTotal += valorProduto * quantidade;
        }
        if(qtdCamiseta > 0){
            System.out.println("Camisetas vendida: "+ qtdCamiseta);
        }
        if(qtdCalcaJeans > 0){
            System.out.println("Calcas jeans vendidas: "+ qtdCalcaJeans);
        }
        if(qtdJaqueta > 0){
            System.out.println("Jaquetas vendidas: "+ qtdJaqueta);
        }
        if(qtdBone > 0){
            System.out.println("Bonés vendidos: "+ qtdBone);
        }
        System.out.printf("O valor total:R$ %.2f%n ", valorTotal);
        sc.close();
    }
}
