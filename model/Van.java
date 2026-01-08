package model;

public class Van extends Veiculo {
    private int qtdAssentos;
    private double peso;

    public Van(boolean ehMetalica, Double valorFabricacao, int qtd, int qtdAssentos, double peso) {
        super(ehMetalica, valorFabricacao, qtd);
        this.qtdAssentos = qtdAssentos;
        this.peso = peso;
    }

    public int getQtdAssentos() {
        return qtdAssentos;
    }

    public void setQtdAssentos(int qtdAssentos) {
        this.qtdAssentos = qtdAssentos;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public double valorVenda() {
        double percentual;

        if (qtdAssentos < 7 && peso < 1000) {
            percentual = 0.12;
        } else if (qtdAssentos < 7 && peso >= 1000) {
            percentual = 0.19;
        } else if (qtdAssentos >= 7 && peso < 1000) {
            percentual = 0.35;
        } else {
            percentual = 0.47;
        }

        return valorFabricacao * (1 + percentual);
    }

    public double valorSeguro() {
        return 0.05 * valorVenda();
    }

    @Override
    public String toString() {
        return "=== RESUMO ===\n"
                + "Peso: " + peso + "\n"
                + "É metálica: " + ehMetalica + "\n"
                + "Assentos: " + qtdAssentos + "\n"
                + "Valor de fabricação: " + valorFabricacao + "\n"
                + "Valor de venda: " + valorVenda() + "\n"
                + "Valor seguro: " + valorSeguro() + "\n"
                + "Quantidade: " + qtd;
    }

}
