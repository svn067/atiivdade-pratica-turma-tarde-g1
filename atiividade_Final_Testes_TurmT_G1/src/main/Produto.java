package org.senai.exemplos;

// Superclasse
public abstract class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }



    public void calcularDesconto() {
        double percentual = 0;
        double desconto = getPreco() * (percentual/100);
        double precoFinal = getPreco() - desconto;
        System.out.println("\nSeu desconto é de " + desconto + ". O total fica em " + precoFinal);
    }

    public void exibirInfo() {
        System.out.println("\nProduto: " + nome + "\nPreço: " + preco);
    }
}
