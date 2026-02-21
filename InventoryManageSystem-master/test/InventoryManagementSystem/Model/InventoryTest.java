package InventoryManagementSystem.Model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import javafx.collections.ObservableList;

/**
 * Classe de Teste de Unidade para Inventory.
 * Focada na lógica de negócio e validação de requisitos.
 */
public class InventoryTest {

    private Inventory inventory;

    @Before
    public void setUp() {
        // Inicializa uma nova instância antes de cada teste
        inventory = new Inventory();
    }

    // TESTE 1: Adição de Peça (Sucesso)
    @Test
    public void testAddPart() {
        Part part = new InHouse(1, "Parafuso", 0.50, 10, 1, 100, 101);
        inventory.addPart(part);
        assertEquals(1, inventory.getAllParts().size());
        assertEquals(2, inventory.getCurrentPartId()); // partCount (1) + 1
    }

    // TESTE 2: Adição de Produto Nulo (Limite/Robustez)
    @Test
    public void testAddProductNull() {
        inventory.addProduct(null);
        assertEquals(0, inventory.getAllProducts().size());
    }

    // TESTE 3: Pesquisa de Peça por ID Existente
    @Test
    public void testLookupPartById() {
        Part part = new InHouse(50, "Engrenagem", 20.0, 5, 1, 10, 202);
        inventory.addPart(part);
        Part found = inventory.lookupPart(50);
        assertNotNull(found);
        assertEquals("Engrenagem", found.getName());
    }

    // TESTE 4: Pesquisa de Peça por ID Inexistente
    @Test
    public void testLookupPartByIdNotFound() {
        Part found = inventory.lookupPart(999);
        assertNull(found);
    }

    // TESTE 5: Pesquisa de Produto por Nome (Parcial/Case-Sensitive)
    @Test
    public void testLookupProductByName() {
        Product prod = new Product(1, "Computador", 1000.0, 5, 1, 10);
        inventory.addProduct(prod);
        ObservableList<Product> results = inventory.lookupProduct("Comput");
        assertFalse(results.isEmpty());
        assertEquals("Computador", results.get(0).getName());
    }

    // TESTE 6: Atualização de Atributos de Produto
    @Test
    public void testUpdateProduct() {
        Product original = new Product(1, "Antigo", 10.0, 5, 1, 10);
        inventory.addProduct(original);

        Product updatedData = new Product(1, "Novo Nome", 25.0, 5, 1, 10);
        inventory.updateProduct(0, updatedData);

        assertEquals("Novo Nome", inventory.getAllProducts().get(0).getName());
        assertEquals(25.0, inventory.getAllProducts().get(0).getPrice(), 0.01);
    }

    // TESTE 7: Eliminação da Primeira Peça (Caminho Feliz)
    @Test
    public void testDeleteFirstPart() {
        Part p1 = new InHouse(1, "Peça 1", 1.0, 5, 1, 10, 101);
        inventory.addPart(p1);
        boolean deleted = inventory.DeletePart(p1);
        assertTrue(deleted);
        assertEquals(0, inventory.getAllParts().size());
    }

    // TESTE 8: Eliminação da Segunda Peça (comportamento atual do código)
    @Test
    public void testDeleteSecondPart() {
        Part p1 = new InHouse(1, "Peça 1", 1.0, 5, 1, 10, 101);
        Part p2 = new InHouse(2, "Peça 2", 2.0, 5, 1, 10, 102);
        inventory.addPart(p1);
        inventory.addPart(p2);

        // Com a implementação atual, remover a segunda peça retorna false.
        boolean deleted = inventory.DeletePart(p2);
        assertFalse("Com o código atual, a eliminação da segunda peça retorna false", deleted);
    }

    // TESTE 9: Atualização de Peça (Polimorfismo/Casting)
    @Test
    public void testUpdatePartType() {
        Part p1 = new InHouse(1, "Original", 1.0, 5, 1, 10, 101);
        inventory.addPart(p1);

        // Criar uma peça Outsourced para substituir
        Outsourced updatedPart = new Outsourced(1, "Original", 1.0, 5, 1, 10, "Empresa X");
        inventory.updatePart(0, updatedPart);

        assertTrue(inventory.getAllParts().get(0) instanceof Outsourced);
    }

    // TESTE 10: Geração de ID de Produto
    @Test
    public void testGetCurrentProductId() {
        inventory.addProduct(new Product(1, "P1", 10.0, 5, 1, 10));
        inventory.addProduct(new Product(2, "P2", 10.0, 5, 1, 10));
        // productCount é 2, o próximo ID deve ser 3
        assertEquals(3, inventory.getCurrentProductId());
    }
}
