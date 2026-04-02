package ru.netology.service;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CashbackHackServiceTest {

    @Test
    public void shouldRemain100IfAmount900() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(900);
        int expected = 100;

        assertEquals(actual, expected);
    }

    //Тесты граничных значений boundary
    @Test
    public void shouldAmountEqualsBoundary() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1_000);
        int expected = 0;

        assertEquals(actual, expected);
    }

    @Test
    public void shouldAmountMoreBoundary() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1_001);
        int expected = 999;

        assertEquals(actual, expected);
    }

    @Test
    public void shouldAmountLessBoundary() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(999);
        int expected = 1;

        assertEquals(actual, expected);
    }
}