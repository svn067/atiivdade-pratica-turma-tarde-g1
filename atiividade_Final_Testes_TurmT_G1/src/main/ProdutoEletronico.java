package org.senai.exemplos;

public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void calcularDesconto() {
        double percentual = 10;
        double desconto = getPreco() * (percentual/100);
        double precoFinal = getPreco() - desconto;
        System.out.println("\nSeu desconto é de " + desconto + ". O total fica em " + precoFinal);
    }

    public void exibirGarantia() {
        System.out.println("\nGarantia: " + garantiaMeses + " meses");
    }
}
