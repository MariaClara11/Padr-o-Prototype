package padroescriacao.prototype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        Produto produto = new Produto(
                "Notebook Gamer",
                5500.00,
                new Fornecedor("Tech Supplies", "11.222.333/0001-44")
        );

        Produto produtoClone = produto.clone();
        produtoClone.setNome("Notebook Gamer - Edição Especial");
        produtoClone.setPreco(6200.00);
        produtoClone.getFornecedor().setNome("Tech Supplies Premium");

        assertEquals(
                "Produto{nome='Notebook Gamer', preco=5500.0, fornecedor=Fornecedor{nome='Tech Supplies', cnpj='11.222.333/0001-44'}}",
                produto.toString()
        );

        assertEquals(
                "Produto{nome='Notebook Gamer - Edição Especial', preco=6200.0, fornecedor=Fornecedor{nome='Tech Supplies Premium', cnpj='11.222.333/0001-44'}}",
                produtoClone.toString()
        );
    }
}
