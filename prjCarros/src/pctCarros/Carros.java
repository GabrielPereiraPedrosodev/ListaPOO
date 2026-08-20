package pctCarros;

public class Carros extends Veiculos {
    private int quantidadePortas;

    public Carros(String marca, String modelo, int ano, int quantidadePortas) {
        setMarca(marca);
        setModelo(modelo);
        setAno(ano);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public void exibirInfo() {
        System.out.println("marca: " + getMarca());
        System.out.println("modelo: " + getModelo());
        System.out.println("ano: " + getAno());
        System.out.println("quantidade de portas: " + quantidadePortas);
    }
}