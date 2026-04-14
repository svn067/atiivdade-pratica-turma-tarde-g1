package teste;

import org.senai.exemplos.Produto;
import org.senai.exemplos.ProdutoEletronico;

// Classe principal
public class Main {
    public static void main(String[] args) {
        ProdutoEletronico p1 = new ProdutoEletronico("Xbox", 2000, 3);
        p1.exibirInfo();
        p1.exibirGarantia();
        p1.calcularDesconto();

         }
}