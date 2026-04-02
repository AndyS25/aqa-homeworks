package ru.netology.service;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CashbackHackServiceTest {

    @Test
    public void shouldRemain100IfAmount900() {
        CashbackHackService service = new CashbackHackService();

        int expected = 100;
        int actual = service.remain(900);

        assertEquals(expected, actual);
    }

    //Тесты граничных значений boundary
    @Test
    public void shouldAmountEqualsBoundary() {
        CashbackHackService service = new CashbackHackService();

        int expected = 0;
        int actual = service.remain(1_000);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldAmountMoreBoundary() {
        CashbackHackService service = new CashbackHackService();

        int expected = 999;
        int actual = service.remain(1_001);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldAmountLessBoundary() {
        CashbackHackService service = new CashbackHackService();

        int expected = 1;
        int actual = service.remain(999);

        assertEquals(expected, actual);
    }
}