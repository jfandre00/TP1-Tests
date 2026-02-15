import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ScientificCalculatorTest {

    private ScientificCalculator calc;

    // 1 - Configuração
    @BeforeEach
    void setUp() {
        calc = new ScientificCalculator();
    }

    // 2 - Testes de Caminho Feliz

    @Test
    @DisplayName("Soma: Deve retornar a soma correta de dois números")
    void deveSomarDoisNumerosCorretamente() {
        assertEquals(15.0, calc.add(10.0, 5.0), "10 + 5 deve ser 15");
    }

    @Test
    @DisplayName("Subtração: Deve retornar a diferença correta")
    void deveSubtrairDoisNumerosCorretamente() {
        assertEquals(12.0, calc.subtract(20.0, 8.0), "20 - 8 deve ser 12");
    }

    @Test
    @DisplayName("Raiz Quadrada: Deve calcular corretamente para números positivos")
    void deveCalcularRaizQuadradaDeNumeroPositivo() {
        assertEquals(5.0, calc.squareRoot(25.0), 0.0001, "Raiz de 25 deve ser 5");
    }
    
    @Test
    @DisplayName("Logaritmo: Deve calcular log natural corretamente")
    void deveCalcularLogaritmoCorretamente() {
        assertEquals(1.0, calc.log(Math.E), 0.0001, "Log de 'e' deve ser 1");
    }

    @Test
    @DisplayName("Seno: Deve converter graus para radianos e calcular seno")
    void deveCalcularSenoCorretamente() {
        assertEquals(1.0, calc.sin(90), 0.0001, "Seno de 90 graus deve ser 1");
        assertEquals(0.0, calc.sin(0), 0.0001, "Seno de 0 graus deve ser 0");
    }

    // 3 - Testes de Exceção

    @Test
    @DisplayName("Divisão: Deve lançar erro ao dividir por zero")
    void deveLancarExcecaoAoDividirPorZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calc.divide(10.0, 0.0);
        });
        assertEquals("Division by zero", exception.getMessage());
    }

    @Test
    @DisplayName("Raiz Quadrada: Deve lançar erro para números negativos")
    void deveLancarExcecaoParaRaizQuadradaNegativa() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calc.squareRoot(-9.0);
        });
        assertEquals("Negative number", exception.getMessage());
    }
}