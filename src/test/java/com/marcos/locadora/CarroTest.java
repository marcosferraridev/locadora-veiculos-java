package com.marcos.locadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarroTest {

    @Test
    void deveCalcularDiaria() {
        Carro carro = new Carro("Onix","GM","AAA",2024,100);
        assertEquals(500, carro.calculoDiaria(5));
    }

    @Test
    void deveAlugarEDevolver() {
        Carro carro = new Carro("Onix","GM","AAA",2024,100);
        assertTrue(carro.isDisponivel());
        carro.alugar();
        assertFalse(carro.isDisponivel());
        carro.devolver();
        assertTrue(carro.isDisponivel());
    }
}
