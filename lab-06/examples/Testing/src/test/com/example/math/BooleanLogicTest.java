package com.example.math;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BooleanLogicTest {

    @Test
    void testAnd() {
        assertTrue(BooleanLogic.And(true, true));
        assertFalse(BooleanLogic.And(true, false));
        assertFalse(BooleanLogic.And(false, true));
        assertFalse(BooleanLogic.And(false, false));
    }

    @Test
    void testOr() {
        assertTrue(BooleanLogic.Or(true, true));
        assertTrue(BooleanLogic.Or(true, false));
        assertTrue(BooleanLogic.Or(false, true));
        assertFalse(BooleanLogic.Or(false, false));
    }

    @Test
    void testNot() {
        assertFalse(BooleanLogic.Not(true));
        assertTrue(BooleanLogic.Not(false));
    }

    @Test
    void testXor() {
        assertFalse(BooleanLogic.Xor(true, true));
        assertTrue(BooleanLogic.Xor(true, false));
        assertTrue(BooleanLogic.Xor(false, true));
        assertFalse(BooleanLogic.Xor(false, false));
    }
}
