import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClaculadoraTest {
    private Calculadora calculadora;

    @BeforeEach
    public void setUp(){
        calculadora = new Calculadora();
    }

    @Test
    public void testSuma(){
        assertEquals(6,calculadora.suma(4,2));
    }
   @Test
    public void testRest(){
        assertEquals(7,calculadora.rest(10,3));
    }

    @Test
    public void testMultiplicar(){
        assertEquals(15,calculadora.multiplicar(5,3));
    }
    @Test
    public void testDividir(){
        assertEquals(4,calculadora.dividir(24,6));
    }
    @Test
    public void potencia(){
        assertEquals(125, calculadora.potencia(5,3));
    }
    @Test
    public void testRaiz(){
        assertEquals(3,calculadora.raiz(9));
    }
}
