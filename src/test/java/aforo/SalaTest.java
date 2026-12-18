package aforo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

class SalaTest {

    @Test
    @DisplayName("P01: entrar - Caso normal - Dejar entrar habiendo sitio")
    void p01_entrarConSitio() {
        // Arrange
        Sala sala = new Sala(50, 10);
        int personas = 5;
        boolean retornoEsperado = true;
        int ocupacionEsperada = 15;

        // Act
        boolean resultado = sala.entrar(personas);

        // Assert
        assertEquals(retornoEsperado, resultado, "entrar debe devolver true");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación debe quedar en 15");
    }

    @Test
    @DisplayName("P02: entrar - Valor límite - Permitir llenar la sala justo")
    void p02_llenarLaSala() {
        // Arrange
        Sala sala = new Sala(50, 40);
        int personas = 10;
        boolean retornoEsperado = true;
        int ocupacionEsperada = 50;

        // Act
        boolean resultado = sala.entrar(personas);

        // Assert
        assertEquals(retornoEsperado, resultado, "entrar debe devolver true");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación debe quedar en 50");
    }

    @Test
    @DisplayName("P03: entrar - Valor límite - Rechazar una persona más que el aforo")
    void p03_superarElAforo() {
        // Arrange
        Sala sala = new Sala(50, 40);
        int personas = 11;
        boolean retornoEsperado = false;
        int ocupacionEsperada = 40;

        // Act
        boolean resultado = sala.entrar(personas);

        // Assert
        assertEquals(retornoEsperado, resultado, "entrar debe devolver false");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación debe quedar en 40");
    }

    @Test
    @DisplayName("P04: entrar - Valor límite - Rechazar un grupo de cero personas")
    void p04_entrarCero() {
        // Arrange
        Sala sala = new Sala(50, 10);
        int ocupacionEsperada = 10;

        // Act
        Executable accion = () -> sala.entrar(0);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Debe lanzar IllegalArgumentException");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación no debe cambiar");
    }

    @Test
    @DisplayName("P05: salir - Caso normal - Descontar las personas que salen")
    void p05_salirAlgunas() {
        // Arrange
        Sala sala = new Sala(50, 20);
        int ocupacionEsperada = 15;

        // Act
        sala.salir(5);

        // Assert
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación debe quedar en 15");
    }

    @Test
    @DisplayName("P06: salir - Valor límite - Permitir que salgan todas")
    void p06_salirTodas() {
        // Arrange
        Sala sala = new Sala(50, 20);
        int ocupacionEsperada = 0;

        // Act
        sala.salir(20);

        // Assert
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación debe quedar en 0");
    }

    @Test
    @DisplayName("P07: salir - Valor límite - Rechazar que salga una persona más de las que hay")
    void p07_salirDeMas() {
        // Arrange
        Sala sala = new Sala(50, 20);
        int ocupacionEsperada = 20;

        // Act
        Executable accion = () -> sala.salir(21);

        // Assert
        assertThrows(IllegalStateException.class, accion, "Debe lanzar IllegalStateException");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación no debe cambiar");
    }

    @Test
    @DisplayName("P08: salir - Caso de error - Rechazar un número negativo de personas")
    void p08_salirNegativo() {
        // Arrange
        Sala sala = new Sala(50, 20);
        int ocupacionEsperada = 20;

        // Act
        Executable accion = () -> sala.salir(-3);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Debe lanzar IllegalArgumentException");
        assertEquals(ocupacionEsperada, sala.getOcupacion(), "La ocupación no debe cambiar");
    }
}
