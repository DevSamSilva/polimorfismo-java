package app;

import java.util.Scanner;

import model.Carro;
import model.Moto;
import model.Van;
import model.Veiculo;
import model.vetorVeiculos;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        vetorVeiculos vv = new vetorVeiculos();
        System.out.println("Quantidade de veiculos:");
        int qtdVeiculos = sc.nextInt();

        for (int i = 1; i <= qtdVeiculos; i++) {
            System.out.println("Veiculo: " + i);
            System.out.println("È cor metálica(true / false): ");
            boolean ehMetalica = sc.nextBoolean();

            System.out.println("Valor de fabricação:");
            Double valorFabricacao = sc.nextDouble();

            System.out.println("Quantidades:");
            int qtd = sc.nextInt();

            System.out.println("Carro(1), Moto(2), Van(3) ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Numero de portas:");
                    int qtdPortas = sc.nextInt();
                    System.out.println("Possui cambio automático(True/False): ");
                    boolean temCambio = sc.nextBoolean();
                    Veiculo c = new Carro(qtdPortas, temCambio, ehMetalica, valorFabricacao, qtd);
                    vv.adicionarVeiculo(c);
                    break;
                case 2:
                    System.out.println("Cilindradas: ");
                    Double cilindrada = sc.nextDouble();
                    Veiculo m = new Moto(ehMetalica, valorFabricacao, qtd, cilindrada);
                    vv.adicionarVeiculo(m);
                    break;
                case 3:
                    System.out.println("Quantidade de assentos: ");
                    int qtdAssentos = sc.nextInt();
                    System.out.println("Peso: ");
                    Double peso = sc.nextDouble();
                    Veiculo v = new Van(ehMetalica, valorFabricacao, qtd, qtdAssentos, peso);
                    vv.adicionarVeiculo(v);
                    break;
                default:
                    System.out.println("Opção invalida");
                    break;

            }
        }

        System.out.println("Veiculo com valor de produção mais cara: " + vv.maiorValor());

        for (Veiculo v : vv.listarVeiculos()) {
            System.out.println(v);
        }

        sc.close();

    }

}
