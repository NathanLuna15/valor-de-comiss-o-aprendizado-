package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeDoVendedor;
    double totalDeVendas;
    double percentualComicao;
    double valorComicao;

    public void ObiterDados(){
        Scanner list = new Scanner(System.in);
        System.out.print("nome do vendedor: ");
        nomeDoVendedor = list.nextLine();
        System.out.print("total de vendas do mes: ");
        totalDeVendas = list.nextDouble();
       CalcularComicao();
    }

    public void CalcularComicao(){
        if(totalDeVendas < 20000){
            percentualComicao = 5;

        }else {

            percentualComicao = 10;
        }

        valorComicao = totalDeVendas * percentualComicao / 100;
        ExibirResultado();
    }

    public void ExibirResultado(){
        System.out.println();
        System.out.println("NOME DO VENDEDOR: " + nomeDoVendedor);
        System.out.println("TOTAL DE VENDAS: " + totalDeVendas);
        System.out.println("PERCENTUAL DE VENDAS: " + percentualComicao);
        System.out.println("VALOR DE COMIÇÃO: " + valorComicao);


    }

}
