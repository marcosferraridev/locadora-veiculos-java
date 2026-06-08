package com.marcos.locadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoTest {

    @Test
    void deveRetornarDadosDoVeiculo() {
        Carro carro = new Carro("Onix","GM","AAA",2024,100);

        assertEquals("Onix", carro.getModelo());
        assertEquals("GM", carro.getMarca());
        assertEquals("AAA", carro.getPlaca());
        assertEquals(2024, carro.getAno());
        assertEquals(100, carro.getValordiaria());
        assertTrue(carro.isDisponivel());
    }
}
