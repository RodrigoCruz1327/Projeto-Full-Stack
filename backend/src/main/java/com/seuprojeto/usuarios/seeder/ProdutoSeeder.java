package com.seuprojeto.usuarios.seeder;

import com.seuprojeto.usuarios.models.ProdutoModel;
import com.seuprojeto.usuarios.repositories.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

// Indica que essa classe é um componente gerenciado pelo Spring
@Component
public class ProdutoSeeder implements CommandLineRunner {

    // Injeção de dependência do repository
    private final ProdutoRepository produtoRepository;

    // Construtor para injetar o repository
    public ProdutoSeeder(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // Esse método roda automaticamente quando a aplicação inicia
    @Override
    public void run(String... args) {

        // Só insere os produtos se o banco estiver vazio
        if (produtoRepository.count() == 0) {

            ProdutoModel produto1 = new ProdutoModel();
            produto1.setNome("Caneta");
            produto1.setValor(3.50);

            ProdutoModel produto2 = new ProdutoModel();
            produto2.setNome("Caderno");
            produto2.setValor(15.00);

            ProdutoModel produto3 = new ProdutoModel();
            produto3.setNome("Mochila");
            produto3.setValor(120.00);

            ProdutoModel produto4 = new ProdutoModel();
            produto4.setNome("Borracha");
            produto4.setValor(2.50);

            // Cria lista de produtos
            List<ProdutoModel> produtos = Arrays.asList(
                    produto1, produto2, produto3, produto4
            );

            // Salva todos no banco de dados
            produtoRepository.saveAll(produtos);

            System.out.println("Seeder: Produtos iniciais inseridos no banco.");
        } else {
            System.out.println("Seeder: Produtos já existem no banco. Nenhuma inserção realizada.");
        }
    }
}