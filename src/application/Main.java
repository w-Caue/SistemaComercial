package application;

import enums.CategoriaProduto;
import models.Cliente;
import models.ClientePF;
import models.ClientePJ;
import models.Produto;
import service.SistemaComercialMap;
import service.exceptions.ClienteExisteException;
import service.exceptions.ClienteNaoExisteException;
import service.exceptions.ProdutoExisteException;
import service.exceptions.ProdutoNaoExisteException;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args){
        SistemaComercialMap sistemaComercialMap = new SistemaComercialMap();

        boolean iniciar = true;

        while (iniciar){
            String opcao = JOptionPane.showInputDialog(null, """
                    Escolha uma opcao:
                    1 - Cadastrar Produto
                    2 - Pesquisar Produto Pelo Código
                    3 - Pesquisar Produto Pela Categoria
                    4 - Remover Produto
                    5 - Cadastrar Cliente
                    6 - Pesquisar Cliente Pelo Nome
                    7 - Remover Cliente
                    8 - Sair
                    """);

            if (opcao.equals("1")){
                try {
                    String codigo = JOptionPane.showInputDialog(null, "Digíte o código do produto: ");
                    String descricao = JOptionPane.showInputDialog(null, "Digíte a descrição do produto: ");
                    Double precoVenda = Double.parseDouble(JOptionPane.showInputDialog(null, "Digíte o preço do produto: "));
                    Integer quantidadeEmEstoque = Integer.parseInt(JOptionPane.showInputDialog(null, "Digíte a quantidade do produto: "));
                    String categoria = JOptionPane.showInputDialog(null, """
                            Digíte a categoria do produto:
                            (Alimento) (Tecnologia) (Roupa)
                            """);

                    CategoriaProduto categoriaConvertida =  CategoriaProduto.valueOf(categoria.toUpperCase());

                    Produto produto = new Produto(codigo, descricao,precoVenda,quantidadeEmEstoque,categoriaConvertida);

                    sistemaComercialMap.cadastrarProduto(produto);

                    JOptionPane.showMessageDialog(null,"Produto cadastrado com sucesso!");
                } catch (ProdutoExisteException e) {
                    JOptionPane.showMessageDialog(null,e.getMessage());
                }
            } else if (opcao.equals("2")) {
                try {
                    String codigo = JOptionPane.showInputDialog(null, "Digíte o código do produto que deseja Pesquisar");

                    Produto produtoPesquisado = sistemaComercialMap.pesquisarProdutoPeloCodigo(codigo);

                    JOptionPane.showMessageDialog(null, produtoPesquisado);
                } catch (ProdutoNaoExisteException e){
                    JOptionPane.showMessageDialog(null,e.getMessage());
                }
            } else if (opcao.equals("3")) {
                String categoria = JOptionPane.showInputDialog(null, """
                            Digíte a categoria do produto:
                            (Alimento) (Tecnologia) (Roupa)
                            """);

                CategoriaProduto categoriaConvertida =  CategoriaProduto.valueOf(categoria.toUpperCase());

                List<Produto> listaDeProdutos = sistemaComercialMap.pesquisarProdutoPelaCategoria(categoriaConvertida);

                JOptionPane.showMessageDialog(null, listaDeProdutos);
            } else if (opcao.equals("4")) {
                try {
                    String codigo = JOptionPane.showInputDialog(null, "Digíte o código do produto que deseja remover: ");

                    sistemaComercialMap.removerProduto(codigo);

                    JOptionPane.showMessageDialog(null,"Produto removido com sucesso!");
                } catch (ProdutoNaoExisteException e){
                    JOptionPane.showMessageDialog(null,e.getMessage());
                }
            } else if (opcao.equals("5")) {
                int tipoCliente = JOptionPane.showConfirmDialog(null, """
                        O Cliente que deseja cadastrar é do tipo Pessoa Jurídica (CNPJ)?  
                        """, "Tipo do Cliente", JOptionPane.YES_NO_OPTION);
                if (tipoCliente == JOptionPane.YES_OPTION){
                    try {
                        String nome = JOptionPane.showInputDialog(null, "Digíte o Nome do Cliente: ");
                        String endereco = JOptionPane.showInputDialog(null, "Digíte o Endereço do Cliente: ");
                        String email = JOptionPane.showInputDialog(null, "Digíte o Email do Cliente: ");
                        String cnpj = JOptionPane.showInputDialog(null, "Digíte o CNPJ do Cliente: ");

                        ClientePJ clientePJ = new ClientePJ(nome,endereco,email,cnpj);

                        sistemaComercialMap.cadastrarCliente(clientePJ);
                        JOptionPane.showMessageDialog(null,"Cliente cadastrado com sucesso!");
                    } catch (ClienteExisteException e){
                        JOptionPane.showMessageDialog(null,e.getMessage());
                    }
                } else {
                    try {
                        String nome = JOptionPane.showInputDialog(null, "Digíte o Nome do Cliente: ");
                        String endereco = JOptionPane.showInputDialog(null, "Digíte o Endereço do Cliente: ");
                        String email = JOptionPane.showInputDialog(null, "Digíte o Email do Cliente: ");
                        String cpf = JOptionPane.showInputDialog(null, "Digíte o CPF do Cliente: ");

                        ClientePF clientePF = new ClientePF(nome,endereco,email,cpf);

                        sistemaComercialMap.cadastrarCliente(clientePF);
                        JOptionPane.showMessageDialog(null,"Cliente cadastrado com sucesso!");
                    } catch (ClienteExisteException e){
                        JOptionPane.showMessageDialog(null,e.getMessage());
                    }
                }
            } else if (opcao.equals("6")){
                try {
                    String nome = JOptionPane.showInputDialog(null, "Digíte o nome do cliente que deseja pesquisar: ");

                    List<Cliente> listaDeClientes = sistemaComercialMap.pesquisarClientesPeloNome(nome);

                    JOptionPane.showMessageDialog(null,listaDeClientes);
                } catch (ClienteNaoExisteException e){
                    JOptionPane.showMessageDialog(null,e.getMessage());
                }
            } else if (opcao.equals("7")) {
                try {
                    String email = JOptionPane.showInputDialog(null, "Digíte o email do cliente que deseja remover: ");

                    sistemaComercialMap.removerCliente(email);

                    JOptionPane.showMessageDialog(null,"Cliente removido com sucesso!");
                } catch (ClienteNaoExisteException e){
                    JOptionPane.showMessageDialog(null,e.getMessage());
                }
            } else if (opcao.equals("8")) {
                iniciar = false;
                JOptionPane.showMessageDialog(null,"Até mais!");
            } else {
                JOptionPane.showMessageDialog(null,"Digite apenas as opções disponíveis!");
            }
        }
    }
}
