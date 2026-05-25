package model;

public class Unidade {
    private String endereco;
    private int capacidade;
    private int maquinas;

    public Unidade(String endereco, int capacidade, int maquinas) {
        this.endereco = endereco;
        this.capacidade = capacidade;
        this.maquinas = maquinas;
    }

    public void abrir() {
        System.out.println("Aberta: " + endereco);
    }

    public void fechar() {
        System.out.println("Fechada");
    }

    public boolean lotada(int qtd) {
        return qtd >= capacidade;
    }

    public void addMaquina() {
        this.maquinas++;
    }

    public void removeMaquina() {
        if (this.maquinas > 0) {
            this.maquinas--;
        }
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getMaquinas() {
        return maquinas;
    }

    public void setMaquinas(int maquinas) {
        this.maquinas = maquinas;
    }
}
