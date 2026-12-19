package aRetomada.Semana1.SistemaDeContrato.Dominio;

import java.util.Objects;

public class Cliente {
    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) {
        if(nome == null || cpf == null){
            throw new RuntimeException();
        }
        this.nome = nome;
        this.cpf = cpf;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);

    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", registro='" + cpf + '\'' +
                '}';
    }




    public String getRegistro() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
