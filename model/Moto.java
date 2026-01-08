package model;

public class Moto extends Veiculo {
    private double cilindrada;

    public Moto(boolean ehMetalica, Double valorFabricacao, int qtd, double cilindrada) {
        super(ehMetalica, valorFabricacao, qtd);
        this.cilindrada = cilindrada;
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;
    }

    public double valorVenda() {
        double percentual;

        if (cilindrada < 500 && !ehMetalica) {
            percentual = 0.05;
        } else if (cilindrada < 500 && ehMetalica) {
            percentual = 0.11;
        } else if (cilindrada >= 500 && !ehMetalica) {
            percentual = 0.25;
        } else {
            percentual = 0.27;
        }

        return valorFabricacao * (1 + percentual);
    }

    public double valorSeguro() {
        return 0.05 * valorVenda();
    }

    @Override
    public String toString() {
        return "=== RESUMO ===\n"
                + "Cilindrada: " + cilindrada + "\n"
                + "É metálica: " + ehMetalica + "\n"
                + "Valor de fabricação: " + valorFabricacao + "\n"
                + "Valor de venda: " + valorVenda() + "\n"
                + "Valor seguro: " + valorSeguro() + "\n"
                + "Quantidade: " + qtd;
    }

}
