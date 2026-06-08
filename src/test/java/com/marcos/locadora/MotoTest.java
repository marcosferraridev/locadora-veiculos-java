package com.marcos.locadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotoTest {

    @Test
    void deveCalcularDiaria() {
        Moto moto = new Moto("CB500","Honda","BBB",2024,80,500);
        assertEquals(240, moto.calculoDiaria(3));
    }
}
