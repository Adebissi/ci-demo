package com.formation.ci;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionDeDeuxEntiers() {
        assertEquals(6, calc.additionner(2, 3));
    }

    @Test
    void soustractionDeDeuxEntiers() {
        assertEquals(1, calc.soustraire(3, 2));
    }

    @Test
    void multiplicationDeDeuxEntiers() {
        assertEquals(6, calc.multiplier(2, 3));
    }

    @Test
    void divisionDeDeuxEntiers() {
        assertEquals(2.5, calc.diviser(5, 2), 0.0001);
    }

    @Test
    void divisionParZeroLeveUneException() {
        assertThrows(IllegalArgumentException.class, () -> calc.diviser(1, 0));
    }
}
