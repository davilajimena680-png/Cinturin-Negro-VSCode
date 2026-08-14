import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PersonaTest {

    @Test
    void testGetNombre() {
        persona persona = new persona("Jimena", 20, "jimena@gmail.com");

        assertEquals("Jimena", persona.getNombre());
    }

    @Test
    void testToString() {
        persona persona = new persona("Jimena", 20, "jimena@gmail.com");

        String resultado = persona.toString();

        assertEquals(
            "persona [nombre=Jimena, edad=20, email=jimena@gmail.com]",
            resultado
        );
    }
}