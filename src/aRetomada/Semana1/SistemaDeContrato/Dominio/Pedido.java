package aRetomada.Semana1.SistemaDeContrato.Dominio;

import java.util.Arrays;

public class Pedido {
    private Cliente cliente;
    private Produto[] produtos;
    private int contadorDeProdutos;

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("cliente não pode ser nulo");
        }
        this.produtos = new Produto[10];
        this.cliente = cliente;
    }

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        if (contadorDeProdutos >= produtos.length) {
            throw new IllegalArgumentException("pedido cheio");
        }
        this.produtos[contadorDeProdutos] = produto;
        contadorDeProdutos++;
    }

    public double calcularTotal() {
        double soma = 0;
        for (int i = 0; i < contadorDeProdutos; i++) {
            soma += produtos[i].getPreco();
        }
        return soma;
    }

    public double calcularTotal(double percentualDesconto) {
        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new IllegalArgumentException("percentual deve estar entre 0 e 100");
        }
        double total = calcularTotal();
        return total - (total * percentualDesconto / 100);
    }

    public String listarItens() {
        String nomeDosItens = "";
        for (int i = 0; i < contadorDeProdutos; i++) {
            if (i > 0) {
                nomeDosItens += ", ";
            }
            nomeDosItens += produtos[i].getNome();
        }
        return nomeDosItens;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "cliente=" + cliente +
                ", produtos=" + Arrays.toString(Arrays.copyOf(produtos, contadorDeProdutos)) +
                ", total=" + calcularTotal() +
                '}';
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Produto[] getProdutos() {
        return produtos;
    }
}