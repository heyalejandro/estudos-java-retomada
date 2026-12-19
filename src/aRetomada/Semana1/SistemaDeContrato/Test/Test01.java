package aRetomada.Semana1.SistemaDeContrato.Test;

import aRetomada.Semana1.SistemaDeContrato.Dominio.Cliente;
import aRetomada.Semana1.SistemaDeContrato.Dominio.Pedido;
import aRetomada.Semana1.SistemaDeContrato.Dominio.Produto;

public class Test01 {
    static void main() {

        Cliente luffy = new Cliente("Luffy", "reiDosPiratas");
        Cliente nami = new Cliente("Nami", "Navegadora");


        Cliente clienteTeste1 = new Cliente("Nami", "aaa");
        Cliente clienteTeste2 = new Cliente("Nami", "aaa");

        Produto bebida = new Produto("Bebida", 20.00);
        Produto carne = new Produto("Carne", 70.00);
        Produto mapa = new Produto("Mapa", 999.00);

        Produto[] produtosDoLuffy = {bebida, carne};
        Produto[] produtosDaNami = {mapa};


        //casos válidos


        Pedido pedido1 = new Pedido(luffy);
        Pedido pedido2 = new Pedido(nami);

       pedido1.adicionarProduto(carne);
       pedido1.adicionarProduto(carne);
       pedido1.adicionarProduto(bebida);


        System.out.println(pedido1.listarItens());
        System.out.println(pedido1.calcularTotal());
        System.out.println(pedido1.calcularTotal(13));

        System.out.println(clienteTeste1);
        System.out.println(clienteTeste2);



    }
}
