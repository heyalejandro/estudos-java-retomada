package aRetomada.Semana1.SistemaDeContrato.Dominio;

import java.util.Objects;

public class Produto {
    private String nome;
    private final int id;
    private static int contadorId = 0;
    private double preco;

    public Produto(String nome, double preco){
        if(nome == null || nome.isEmpty()){
            throw new RuntimeException();
        }
        if(preco < 0){
            throw new RuntimeException();
        }

        this.nome = nome;
        this.preco = preco;
        this.id = ++contadorId;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", id=" + id +
                ", preço=" + preco +
                '}';
    }

    public static int getTotalProdutos(){
return contadorId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return id == produto.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public double getPreco() {
        return preco;
    }
}
