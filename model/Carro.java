package model;

public class Carro extends Veiculo {
    private int qtdPortas;
    private boolean cambio;

    public Carro(int qtdPortas, boolean cambio, boolean ehMetalica, Double valorFabricacao, int qtd) {
        super(ehMetalica, valorFabricacao, qtd);
        this.qtdPortas = qtdPortas;
        this.cambio = cambio;
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }

    public boolean isCambio() {
        return cambio;
    }

    public void setCambio(boolean cambio) {
        this.cambio = cambio;
    }

    @Override
    public double valorVenda() {
        double percentual;

        if (qtdPortas == 2 && !cambio) {
            percentual = 0.17;
        } else if (qtdPortas == 2 && cambio) {
            percentual = 0.35;
        } else if (qtdPortas == 4 && !cambio) {
            percentual = 0.31;
        } else {
            percentual = 0.55;
        }

        return valorFabricacao * (1 + percentual);
    }

    public double valorSeguro() {
        return 0.05 * valorVenda();
    }

    @Override
    public String toString() {
        return "=== RESUMO ===\n"
                + "Qtd portas: " + qtdPortas + "\n"
                + "É metálica: " + ehMetalica + "\n"
                + "Câmbio: " + cambio + "\n"
                + "Valor de fabricação: " + valorFabricacao + "\n"
                + "Valor de venda: " + valorVenda() + "\n"
                + "Valor seguro: " + valorSeguro() + "\n"
                + "Quantidade: " + qtd;
    }

}
