package br.com.lsantos;

import br.com.lsantos.dao.generic.jdbc.dao.IProdutoDAO;
import br.com.lsantos.dao.generic.jdbc.dao.ProdutoDAO;
import br.com.lsantos.domain.Produto;
import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ProdutoTest {

    private IProdutoDAO produtoDAO;

    @Test
    public void deveCadastrarProdutoTest() throws Exception {

        produtoDAO = new ProdutoDAO();

        Produto produto = new Produto();

        produto.setCodigo("01");
        produto.setNome("Teclado Gamer");

        Integer countCad = produtoDAO.cadastrar(produto);

        assertTrue(countCad == 1);

        Produto produtoBD = produtoDAO.buscar("01");

        Assert.assertNotNull(produtoBD);

        assertEquals("Devem ter o mesmo código",
                produto.getCodigo(),
                produtoBD.getCodigo());

        assertEquals("Devem ter o mesmo nome",
                produto.getNome(),
                produtoBD.getNome());

    }

}