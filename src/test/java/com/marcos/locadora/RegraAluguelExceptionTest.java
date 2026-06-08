package com.marcos.locadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegraAluguelExceptionTest {

    @Test
    void deveGuardarMensagem() {
        RegraAluguelException ex = new RegraAluguelException("erro");
        assertEquals("erro", ex.getMessage());
    }
}
