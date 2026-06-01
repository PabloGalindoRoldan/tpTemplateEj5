import org.example.Remera;
import org.example.RemeraImportada;
import org.example.RemeraNacional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RemeraTest {

    @Test
    void testRemeraImportada() {
        //arrange
        Remera importada = new RemeraImportada(100.0);
        //act
        //assert
        assertEquals(135.0, importada.calcularPrecioVenta(), 0.001);
    }

    @Test
    void testRemeraNacional() {
        //arrange
        Remera nacional = new RemeraNacional(100.0);
        //act
        //assert
        assertEquals(93.38, nacional.calcularPrecioVenta(), 0.001);
    }
}