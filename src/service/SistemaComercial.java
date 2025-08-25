package service;

import enums.CategoriaProduto;
import models.Cliente;
import models.ClientePF;
import models.ClientePJ;
import models.Produto;
import service.exceptions.ClienteExisteException;
import service.exceptions.ClienteNaoExisteException;
import service.exceptions.ProdutoExisteException;
import service.exceptions.ProdutoNaoExisteException;

import java.util.List;

public interface SistemaComercial {
    boolean existeProduto(String codigoProduto);

    void cadastrarProduto(Produto produto) throws ProdutoExisteException;

    Produto pesquisarProdutoPeloCodigo(String codigoProduto) throws ProdutoNaoExisteException;

    List<Produto> pesquisarProdutoPelaCategoria(CategoriaProduto categoria);

    void removerProduto(String codigoProduto) throws ProdutoNaoExisteException;

    boolean existeCliente(String email);

    void cadastrarCliente(ClientePF cliente) throws ClienteExisteException;

    void cadastrarCliente(ClientePJ cliente) throws ClienteExisteException;

    List<Cliente> pesquisarClientesPeloNome(String nome) throws ClienteNaoExisteException;

    void removerCliente(String email) throws ClienteNaoExisteException;
}
