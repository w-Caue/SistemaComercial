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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaComercialMap implements SistemaComercial{
    private Map<String,Cliente> mapaDeClientes = new HashMap<>();

    private Map<String,Produto> mapaDeProdutos = new HashMap<>();

    @Override
    public boolean existeProduto(String codigoProduto) {
        return mapaDeProdutos.containsKey(codigoProduto);
    }

    @Override
    public void cadastrarProduto(Produto produto) throws ProdutoExisteException {
        if (existeProduto(produto.getCodigo())){
            throw new ProdutoExisteException("Tente novamente, esse produto ja existe");
        }
        mapaDeProdutos.put(produto.getCodigo(),produto);
    }

    @Override
    public Produto pesquisarProdutoPeloCodigo(String codigoProduto) throws ProdutoNaoExisteException {
        if (!existeProduto(codigoProduto)){
            throw new ProdutoNaoExisteException("Tente novamante, esse produto nao existe");
        }
        return mapaDeProdutos.get(codigoProduto);
    }

    @Override
    public List<Produto> pesquisarProdutoPelaCategoria(CategoriaProduto categoria) {
        List<Produto> produtosRetornados = new ArrayList<>();

        for (Produto prod : mapaDeProdutos.values()){
            if (prod.getCategoria().equals(categoria)){
                produtosRetornados.add(prod);
            }
        }
        return produtosRetornados;
    }

    @Override
    public void removerProduto(String codigoProduto) throws ProdutoNaoExisteException {
        if (!existeProduto(codigoProduto)){
            throw new ProdutoNaoExisteException("Tente novamante, esse produto nao existe");
        }
        mapaDeProdutos.remove(codigoProduto);
    }

    @Override
    public boolean existeCliente(String email) {
        return mapaDeClientes.containsKey(email);
    }

    @Override
    public void cadastrarCliente(ClientePF cliente) throws ClienteExisteException {
        if (existeCliente(cliente.getEmail())){
            throw new ClienteExisteException("Tenten novamente, esse Cliente ja foi cadastrado!");
        }
        mapaDeClientes.put(cliente.getEmail(),cliente);
    }

    @Override
    public void cadastrarCliente(ClientePJ cliente) throws ClienteExisteException {
        if (existeCliente(cliente.getEmail())){
            throw new ClienteExisteException("Tenten novamente, esse Cliente ja foi cadastrado!");
        }
        mapaDeClientes.put(cliente.getEmail(),cliente);
    }

    @Override
    public List<Cliente> pesquisarClientesPeloNome(String nome) throws ClienteNaoExisteException {
        List<Cliente> clientesRetornados = new ArrayList<>();

        for (Cliente cliente : mapaDeClientes.values()){
            if (cliente.getNome().equalsIgnoreCase(nome)){
                clientesRetornados.add(cliente);
            }
        }

        if (clientesRetornados.isEmpty()){
            throw new ClienteNaoExisteException("Nao existe Cliente com esse nome!");
        }

        return clientesRetornados;
    }

    @Override
    public void removerCliente(String email) throws ClienteNaoExisteException {
        if (!existeCliente(email)){
            throw new ClienteNaoExisteException("Tente novamente, nao existe cliente com esse Email!");
        }
        mapaDeClientes.remove(email);
    }
}
