package model;

import java.util.ArrayList;

public class vetorVeiculos {
    private ArrayList<Veiculo> veiculos = new ArrayList<>();

    public vetorVeiculos() {
    }

    public ArrayList<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void setVeiculos(ArrayList<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
    }

    public void removerVeiculos(Veiculo v) {
        veiculos.remove(v);
    }

    public double maiorValor() {
        double maior = 0.0;

        for (Veiculo v : veiculos) {
            if (v.getValorFabricacao() > maior) {
                maior = v.getValorFabricacao();
            }
        }

        return maior;
    }

    public ArrayList<Veiculo> listarVeiculos() {
        return veiculos;
    }

}
