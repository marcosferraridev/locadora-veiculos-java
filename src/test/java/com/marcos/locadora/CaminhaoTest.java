package com.marcos.locadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CaminhaoTest {

    @Test
    void deveCalcularDiaria() {
        Caminhao c = new Caminhao("FH","Volvo","CCC",2024,250,"Graos");
        assertEquals(1000, c.calculoDiaria(4));
    }
}
