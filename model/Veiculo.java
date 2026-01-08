package model;

public abstract class Veiculo {
    protected boolean ehMetalica;
    protected Double valorFabricacao;
    protected int qtd;

    public Veiculo(boolean ehMetalica, Double valorFabricacao, int qtd) {
        this.ehMetalica = ehMetalica;
        this.valorFabricacao = valorFabricacao;
        this.qtd = qtd;
    }

    public boolean isEhMetalica() {
        return ehMetalica;
    }

    public void setEhMetalica(boolean ehMetalica) {
        this.ehMetalica = ehMetalica;
    }

    public Double getValorFabricacao() {
        return valorFabricacao;
    }

    public void setValorFabricacao(Double valorFabricacao) {
        this.valorFabricacao = valorFabricacao;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }

    public abstract double valorVenda();

    public abstract double valorSeguro();

    @Override
    public String toString() {
        return "Veiculo [ehMetalica=" + ehMetalica + ", valorFabricacao=" + valorFabricacao + ", qtd=" + qtd + "]";
    }

}
