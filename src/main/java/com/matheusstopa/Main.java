package com.matheusstopa;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        System.out.println("\n========== LISTA DE PRODUTOS ==========");
        //Lista de Produtos
        List<Produto> produtos = List.of(
                new Produto("Notebook", 3500),
                new Produto("Mouse", 80),
                new Produto("Teclado", 200),
                new Produto("Monitor", 1200)
        );

        produtos.forEach(System.out::println);



        System.out.println("\n========== PREDICATE ==========");
        // Predicate -> retorna true ou false
        Predicate<Produto> produtoCaro = produto -> produto.preco() > 1000;

        for (Produto produto : produtos) {
            boolean resultadoPredicate = produtoCaro.test(produto);

            System.out.println(produto.nome() + " é caro? " + resultadoPredicate);
        }



        System.out.println("\n========== FUNCTION ==========");
        // Function -> transforma um valor em outro
        Function<Produto, String> nomeMaiusculo = produto -> produto.nome().toUpperCase();

        for (Produto produto : produtos) {
            String nomeFormatado = nomeMaiusculo.apply(produto);

            System.out.println(nomeFormatado);
        }



        System.out.println("\n========== CONSUMER ==========");
        // Consumer -> recebe um valor e não retorna nada
        Consumer<Produto> mostrarProduto = produto -> System.out.println(produto);

        for (Produto produto : produtos) {
            mostrarProduto.accept(produto);
        }



        System.out.println("\n========== SUPPLIER ==========");
        // Supplier -> não recebe parâmetros e retorna um valor
        Supplier<Produto> produtoPadrao = () -> new Produto("Cadeira", 500);

        Produto produtoGerado = produtoPadrao.get();

        System.out.println(produtoGerado);



        System.out.println("\n========== STREAMS ==========");
        //Uso de Lambdas com Stream
        produtos.stream()
                .filter(produto -> produto.preco() > 100) //Filtra produtos com preço maior que 100
                .map(produto -> produto.nome()) //Pega apenas o nome dos produtos
                .forEach(System.out::println); //Imprime os nomes

    }

}
